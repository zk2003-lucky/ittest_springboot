package com.itbeast.config.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.itbeast.common.constants.SystemConstant;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.common.enums.ResultStatusEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.cache.UserInfo;
import com.itbeast.config.secure.CurrentAdminUser;
import com.itbeast.entity.OperationLog;
import com.itbeast.service.OperationLogService;
import com.itbeast.utils.AddressUtil;
import com.itbeast.utils.IpUtil;
import com.itbeast.utils.WebUtil;
import com.itbeast.web.admin.model.dto.LoginDTO;
import eu.bitwalker.useragentutils.UserAgent;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.NamedThreadLocal;
import org.springframework.stereotype.Component;

import java.text.MessageFormat;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Aspect
@Component
@Slf4j
public class LogAspect {
    @Resource
    private CurrentAdminUser currentAdminUser;
    private final static ThreadLocal<Long> CURRENT_TIME=new NamedThreadLocal<>("Current Time");
    @Resource
    private HttpServletRequest request;
    @Resource
    private ObjectMapper objectMapper;
    private final static ThreadLocal<String> CURRENT_USERNAME = new NamedThreadLocal<>("Current username");
    private final static ThreadLocal<Long> CURRENT_USER_ID = new NamedThreadLocal<>("Current user id");

    @Resource
    private OperationLogService operationLogService;
    @Before(value = "@annotation(myLog)")
    public void doBefore(JoinPoint joinPoint, MyLog myLog){
        CURRENT_TIME.set(System.currentTimeMillis());
        UserInfo userInfo = null;
        try {
            userInfo = currentAdminUser.getUserInfo(WebUtil.getTokenUid());
        } catch (Exception e) {
            log.error("handleLog currentUser.getUserInfo:{}", e.getMessage(), e);
        }
        CURRENT_USERNAME.set(SystemConstant.NOT_LOGIN_USERNAME);
        CURRENT_USER_ID.set(SystemConstant.DEFAULT_ID);
        if (userInfo != null)  {
            CURRENT_USERNAME.set(userInfo.getUsername());
            CURRENT_USER_ID.set(userInfo.getId());
        }else {
            //如果是登录创建人使用account
            if(Objects.equals(BizTypeEnum.LOGIN.getValue(), myLog.bizType().getValue())){
                // 登录参数中获取 username
                List<Object> currentUserList = Stream.of(joinPoint.getArgs())
                        .filter(arg -> arg instanceof LoginDTO)
                        .collect(Collectors.toList());
                if (!currentUserList.isEmpty()) {
                    LoginDTO loginDTO = (LoginDTO) currentUserList.get(0);
                    CURRENT_USERNAME.set(loginDTO.getAccount());
                }
            }
        }
    }


    @AfterThrowing(pointcut = "@annotation(myLog)",throwing = "exception")
    public void doAfterThrowing(JoinPoint joinPoint, MyLog myLog,Exception exception){
        handleLog(joinPoint,myLog,exception,null);
    }



    @AfterReturning(pointcut = "@annotation(myLog)",returning = "jsonResult")
    public void doAfterReturning(JoinPoint joinPoint, MyLog myLog,Object jsonResult){
        handleLog(joinPoint,myLog,null,jsonResult);
    }


    private void handleLog(JoinPoint joinPoint, MyLog myLog,Exception exception,Object jsonResult){
        try {
            OperationLog operationLog=new OperationLog();
            operationLog.setCreator(CURRENT_USER_ID.get());
            operationLog.setCreateName(CURRENT_USERNAME.get());
            operationLog.setStatus(ResultStatusEnum.SUCCESS.getValue());
            String ip = IpUtil.getIp(request);
            operationLog.setIp(ip);
            operationLog.setIpAddress(AddressUtil.getRealAddressByIP(ip));
            UserAgent userAgent = UserAgent.parseUserAgentString(request.getHeader("User-Agent"));
            operationLog.setBrowser(userAgent.getBrowser().getName());
            operationLog.setOs(userAgent.getOperatingSystem().getName());
            operationLog.setBrowserVersion(userAgent.getBrowserVersion().getVersion());
            operationLog.setRequestUrl(request.getRequestURI());
            operationLog.setRequestMethod(request.getMethod());
            // 设置方法名称
            String className = joinPoint.getTarget().getClass().getName();
            String methodName = joinPoint.getSignature().getName();
            operationLog.setMethod(MessageFormat.format("{0}.{1}()",className,methodName));
            // 设置消耗时间
            operationLog.setCostTime(System.currentTimeMillis() - CURRENT_TIME.get());
            operationLog.setOperationType(myLog.bizType().getValue());
            operationLog.setDescription(myLog.description());
            if(myLog.isSaveRequestData()){
                try {
                    //请求的参数
                    Object[] args = joinPoint.getArgs();
                    String params=null;
                    if(args.length!=0){
                        params=objectMapper.writeValueAsString(args);
                    }
                    operationLog.setRequestParam(params);
                } catch (Exception e) {
                    log.error("parse request param error:[{0}]",e);
                }
            }
            if(myLog.isSaveResponseData()){
                operationLog.setResult(objectMapper.writeValueAsString(jsonResult));
            }
            if(Objects.nonNull(exception)){
                operationLog.setStatus(ResultStatusEnum.FAIL.getValue());
                operationLog.setResult(objectMapper.writeValueAsString(exception.getMessage()));
            }
            operationLogService.save(operationLog);
        } catch (Exception e) {
            log.error("handleLog error:{0}",e);
        }

    }

}
