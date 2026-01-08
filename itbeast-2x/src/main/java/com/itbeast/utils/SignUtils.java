package com.itbeast.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.exception.BizException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.DigestUtils;
import org.springframework.web.util.ContentCachingRequestWrapper;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

@Slf4j
public class SignUtils {

    public static SortedMap<String, String> extractParams(ContentCachingRequestWrapper request) throws IOException {
        SortedMap<String, String> params = new TreeMap<>();

        // 1. 提取 URL 参数
        request.getParameterMap().forEach((key, values) -> {
            params.put(key, String.join(",", values));
        });

        // 2. 提取 RequestBody 参数
        byte[] bodyBytes = request.getContentAsByteArray();
        if (bodyBytes.length > 0) {
            String body = new String(bodyBytes, request.getCharacterEncoding());
            parseRequestBody(body, params);
        }

        return params;
    }

    private static void parseRequestBody(String body, SortedMap<String, String> params) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            if (body.startsWith("{")) {
                // JSON 对象
                Map<String, Object> jsonMap = mapper.readValue(body, new TypeReference<Map<String, Object>>() {
                });
                jsonMap.forEach((key, value) -> {
                    if (value != null) {
                        params.put(key, convertToString(value));
                    }
                });
            } else if (body.startsWith("[")) {
                // JSON 数组
                List<Object> jsonList = mapper.readValue(body, new TypeReference<List<Object>>() {
                });
                for (int i = 0; i < jsonList.size(); i++) {
                    if (jsonList.get(i) != null) {
                        params.put("" + i, convertToString(jsonList.get(i)));
                    }

                }
            }
        } catch (Exception e) {
            log.error("parseRequestBody:{0}", e);
            throw new BizException(ResponseCode.AUTHENTICATION_ERROR.getCode(), "解析请求体失败");
        }
    }

    // 转换对象或数组为平铺格式
    private static String convertToString(Object value) {
        StringBuilder sb = new StringBuilder();
        if (value instanceof Map) {
            sb.append("{");
            // 使用 TreeMap 对键进行排序
            Map<String, Object> jsonMap = new TreeMap<>((Map<String, Object>) value);
            jsonMap.forEach((key, mapValue) -> {
                if (mapValue != null) {
                    if (mapValue instanceof Map || mapValue instanceof List) {
                        sb.append(key).append("=").append(convertToString(mapValue)).append(",");
                    } else {
                        sb.append(key).append("=").append(mapValue != null ? mapValue.toString() : "").append(",");
                    }
                }

            });
            if (sb.length() > 1) sb.deleteCharAt(sb.length() - 1); // 删除最后一个逗号
            sb.append("}");
        } else if (value instanceof List) {
            sb.append("[");
            List<Object> jsonList = (List<Object>) value;
            for (Object item : jsonList) {
                if (item instanceof Map || item instanceof List) {
                    sb.append(convertToString(item)).append(",");
                } else {
                    sb.append(item != null ? item.toString() : "").append(",");
                }
            }
            if (sb.length() > 1) sb.deleteCharAt(sb.length() - 1); // 删除最后一个逗号
            sb.append("]");
        } else {
            sb.append(value);
        }
        return sb.toString();
    }

    public static String generateSign(
            SortedMap<String, String> params,
            String path,
            long timestamp,
            String nonce,
            String secret
    ) {
        // 构建签名原始字符串（按参数名排序）
        StringBuilder signStr = new StringBuilder();
        params.forEach((key, value) -> signStr.append(key).append("=").append(value).append("&"));
        // 加入路径、时间戳、随机数
        signStr.append("secret=").append(secret).append("&nonce=").append(nonce).append("&timestamp=").append(timestamp).append("&url=").append(path);

        // 生成签名（使用 MD5）
        return DigestUtils.md5DigestAsHex(signStr.toString().getBytes()).toUpperCase();
    }


}
