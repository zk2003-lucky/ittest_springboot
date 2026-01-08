package com.itbeast.config.secure;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.constants.SystemConstant;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.cache.RedisCache;
import com.itbeast.config.cache.RedisKeys;
import com.itbeast.config.properties.ItBeastProperties;
import com.itbeast.utils.JwtTokenUtil;
import com.itbeast.utils.WebUtil;
import javax.annotation.Resource;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.util.AntPathMatcher;
import org.springframework.util.PathMatcher;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

@Slf4j
public class AdminTokenFilter implements Filter {
    @Resource
    private JwtTokenUtil jwtTokenUtil;
    @Resource
    private ObjectMapper objectMapper;
    @Resource
    private ItBeastProperties itBeastProperties;
    @Resource
    private RedisCache redisCache;
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        /**
         * 1.拿到token
         * 2，校验token
         * 3.校验通过直接执行doFilter方法
         * 4.校验不通过直接回写一个特殊code=401000
         */
        HttpServletRequest servletRequest= (HttpServletRequest) request;
        String requestUrl=servletRequest.getRequestURI();
        log.info("requestUrl:{}",requestUrl);
        PathMatcher matcher=new AntPathMatcher();

        checkTimestamp(servletRequest);
        checkNonce(servletRequest);
        //拿配置的白名单接口地址与当前请求地址进行一一匹配，匹配成功说明是访问白名单接口
        try {
            if(itBeastProperties.getExcludeUrls().stream().noneMatch(excludeUrl->matcher.match(excludeUrl,requestUrl))){
                String accessToken;
                if(servletRequest.getRequestURI().equals(SystemConstant.PREVIEW_URL)){
                    accessToken= request.getParameter("token");
                }else {
                    accessToken= WebUtil.getToken(servletRequest);
                }
                if(jwtTokenUtil.isInvalidAccessToken(accessToken)){
                    throw new BizException(ResponseCode.AUTHENTICATION_ERROR);
                }
                String tokenUid=jwtTokenUtil.getSubject(accessToken);
                if(!redisCache.hasKey(RedisKeys.getAdminOnlinePrefix(tokenUid))){
                    throw new BizException(ResponseCode.AUTHENTICATION_ERROR);
                }

                servletRequest.setAttribute(SystemConstant.JWT_UID,tokenUid);

            }
        }
        catch (BizException e){
            log.error("TokenFilter----doFilter----error:{}",e.getMessage(),e);
            customResponse(response,e.getCode(),e.getMessage());
        }
        catch (Exception e) {
            log.error("TokenFilter----doFilter----error:{}",e.getMessage(),e);
            customResponse(response,ResponseCode.SYSTEM_ERROR.getCode(),ResponseCode.SYSTEM_ERROR.getMessage());
        }
        chain.doFilter(request,response);
    }

    private void customResponse(ServletResponse response,int code, String msg){
        DataResult<Void> result=DataResult.fail(code,msg);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding("UTF-8");
        try(OutputStream outputStream=response.getOutputStream();){
            outputStream.write(objectMapper.writeValueAsString(result).getBytes(StandardCharsets.UTF_8));
            outputStream.flush();
        }catch (Exception exception){
            log.error("customResponse error:{}",exception.getMessage(),exception);
        }
    }

    private void checkTimestamp(HttpServletRequest request) {
        // 时间戳校验逻辑
        String timestamp = request.getHeader("Timestamp");
        if(!StringUtils.hasLength(timestamp)){
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR.getCode(),ResponseCode.DATA_PARAM_ERROR.getMessage());
        }
        long timeMill =  Long.parseLong(timestamp);
        // 获取当前时间
        long currentTime = System.currentTimeMillis();
        // 时间窗口为±5分钟
        long timeWindow = 5 * 60 * 1000;
        // 校验时间戳是否在时间窗口内
        if (Math.abs(currentTime - timeMill) > timeWindow) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR.getCode(),"时间戳不在有效时间范围内");
        }
    }

    private void checkNonce(HttpServletRequest request) {
        // Nonce校验逻辑
        // 获取请求中的Nonce参数
        String nonce = request.getHeader("Nonce");
        if (nonce == null) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR.getCode(),"请求中缺少Nonce参数");
        }
        // 检查Redis中是否已存在该Nonce
        if (redisCache.hasKey(nonce)) {
            throw new IllegalArgumentException("重复的Nonce值，可能是重放攻击");
        }
        redisCache.setCacheObject(nonce, nonce, 6L, TimeUnit.MINUTES);
    }
}
