package com.itbeast.utils;


import com.itbeast.common.constants.SystemConstant;
import javax.servlet.http.HttpServletRequest;
import org.springframework.util.StringUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Objects;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/16
 */
public class WebUtil {
    /**
     * 获取请求token
     *
     * @param request
     * @return token
     */
    public static String getToken(HttpServletRequest request)
    {
        String token = request.getHeader(SystemConstant.ACCESS_TOKEN);
        if (StringUtils.hasLength(token) && token.startsWith(SystemConstant.TOKEN_PREFIX))
        {
            return token.replace(SystemConstant.TOKEN_PREFIX, "");
        }
        return "";
    }
    /**
     * 获取当前请求的HttpServletRequest
     */
    public static HttpServletRequest getCurrentRequest() {
        return ((ServletRequestAttributes) Objects.requireNonNull(RequestContextHolder.getRequestAttributes())).getRequest();
    }

    /**
     * 从request 获取token uid
     */
    public static String getTokenUid(){
        return (String) getCurrentRequest().getAttribute(SystemConstant.JWT_UID);
    }




}
