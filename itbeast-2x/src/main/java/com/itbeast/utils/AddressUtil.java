package com.itbeast.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

import java.text.MessageFormat;
import java.util.concurrent.TimeUnit;

/**
 * 获取地址类
 */
@Slf4j
public class AddressUtil {



    // IP地址查询
    public static final String IP_URL = "http://whois.pconline.com.cn/ipJson.jsp?ip:{0}&json=true";

    // 未知地址
    public static final String UNKNOWN = "XX XX";

    public static String getRealAddressByIP(String ip) {
        // 内网不查询
        if (IpUtil.isInnerIP(ip)) {
            return "内网IP";
        }

        try {
            OkHttpClient okHttpClient = new OkHttpClient.Builder().connectTimeout(60, TimeUnit.SECONDS)//设置连接超时时间
                    .readTimeout(60, TimeUnit.SECONDS)//设置读取超时时间
                    .build();
            String targetUrl= MessageFormat.format(IP_URL,ip);
            Request.Builder builder = new Request.Builder();
            Request request = builder.url(targetUrl).build();
            Response response = okHttpClient.newCall(request).execute();
            ResponseBody body = response.body();
            ObjectMapper objectMapper = new ObjectMapper();
            if(body==null){
                return UNKNOWN;
            }
            JsonNode jsonNode = objectMapper.readTree(body.string());
            // 提取ip和pro字段
            String city = jsonNode.get("city").asText();
            String pro = jsonNode.get("pro").asText();
            return MessageFormat.format("{0} {1}",pro,city);
        } catch (Exception e) {
            log.error("获取地理位置异常 {}", ip);
        }

        return UNKNOWN;
    }

    public static void main(String[] args) {
        getRealAddressByIP("113.116.119.51");
    }
}
