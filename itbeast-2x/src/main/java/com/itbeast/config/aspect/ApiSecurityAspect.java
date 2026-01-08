package com.itbeast.config.aspect;

import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.utils.SignUtils;
import com.itbeast.utils.WebUtil;
import javax.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.util.SortedMap;

@Aspect
@Component
public class ApiSecurityAspect {

    @Before(value = "@annotation(apiSecurity)")
    public void doBefore(JoinPoint joinPoint, ApiSecurity apiSecurity) throws Throwable {
        HttpServletRequest rawRequest = WebUtil.getCurrentRequest();
        ContentCachingRequestWrapper request= (ContentCachingRequestWrapper) rawRequest;

        if (apiSecurity.checkSignature()) {
            verifySignature(request, joinPoint);
        }
    }

    private void verifySignature(ContentCachingRequestWrapper request, JoinPoint joinPoint) throws IOException {
        String receivedSignature = request.getHeader("Signature");
        if (receivedSignature == null) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR.getCode(),"请求中缺少签名参数");
        }

        // 提取其他必要参数
        String timestampParam = request.getHeader("Timestamp");
        long timestamp = Long.parseLong(timestampParam);
        String nonce = request.getHeader("Nonce");
        String pathWithoutContext = extractPathWithoutContext(request);

        // 关键：通过缓存的请求体提取参数
        SortedMap<String, String> allParams = SignUtils.extractParams(request);

        String secret = WebUtil.getToken(request);
        String expectedSignature = SignUtils.generateSign(allParams, pathWithoutContext, timestamp, nonce, secret);

         if (!receivedSignature.equals(expectedSignature)) {
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR.getCode(),"签名校验失败");
        }
    }

    private String extractPathWithoutContext(HttpServletRequest request) {
        String url = request.getRequestURI();
        String contextPath = request.getContextPath();
        return url.startsWith(contextPath) ? url.substring(contextPath.length()) : url;
    }
}
