package com.itbeast.utils;

import javax.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.net.InetAddress;

/**
 * 从http请求中获取ip地址
 */
@Slf4j
public class IpUtil {

    public static String getIp(HttpServletRequest request) {
        String ip = null;
        try {
            if (request == null) {
                return "unknown";
            }
            ip = request.getHeader("x-forwarded-for");
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("Proxy-Client-IP");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("X-Forwarded-For");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("WL-Proxy-Client-IP");
            }
            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getHeader("X-Real-IP");
            }

            if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
                ip = request.getRemoteAddr();
            }
            // 使用代理，则获取第一个IP地址
            if (StringUtils.hasLength(ip) && ip.length() > 15) {
                if (ip.indexOf(",") > 0) {
                    ip = ip.substring(0, ip.indexOf(","));
                }
            }
        } catch (Exception e) {
            log.error("getIpAddr error", e);
            return "unknown";
        }

        return "0:0:0:0:0:0:0:1".equals(ip) ? "127.0.0.1" : ip;
    }

    public static boolean internalIp(int a_ip) {
        return (a_ip >> 24) != 0xa && ((a_ip >> 16) & 0xffff) != 0xc0a8 && ((a_ip >> 22) & 0x3ff) != 0x2b0;
    }

    /**
     * true:内网ip
     * false:不是内网ip
     *
     * @param ip: ip地址
     * @return
     */
    public static boolean isInnerIP(String ip) {
        if ("127.0.0.1".equals(ip)) {
            return true;
        }
        try {
            InetAddress inetAddress = InetAddress.getByName(ip);
            byte[] ipAddressBytes = inetAddress.getAddress();
            int a_ip = ((ipAddressBytes[0] & 0xFF) << 24) |
                    ((ipAddressBytes[1] & 0xFF) << 16) |
                    ((ipAddressBytes[2] & 0xFF) << 8) |
                    (ipAddressBytes[3] & 0xFF);

            return !internalIp(a_ip);
        } catch (Exception e) {
            // 处理转换失败的情况
            return true;
        }
    }

    
}
