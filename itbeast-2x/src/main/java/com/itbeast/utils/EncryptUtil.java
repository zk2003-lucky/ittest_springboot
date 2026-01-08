package com.itbeast.utils;


import lombok.extern.slf4j.Slf4j;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Objects;
import java.util.UUID;

/**
 * 使用密码加密
 */
@Slf4j
public class EncryptUtil {


    // 生成 SHA-256 哈希值
    public static String encode(String plaintext,String salt) {
        try {
            // 获取 SHA-256 消息摘要实例
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            // 将字节数组转换为十六进制字符串
            return bytesToHex(digest.digest(mergePlaintextSalt(plaintext,salt).getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            log.error("{}:SHA-256 转换出错，转换字符为:{}",plaintext,e.getMessage(),e);
        }
        return null;
    }

    // 将字节数组转换为十六进制字符串
    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(2 * hash.length);
        for (byte b : hash) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    private static String mergePlaintextSalt(String plaintext, String salt) {
        plaintext = plaintext == null? "" : plaintext;
        salt = salt == null? "" : salt;

        return salt.isEmpty() ? plaintext : plaintext + "{" + salt + "}";
    }

    /**
     * 密码匹配验证
     * @param encrypted 密文
     * @param plaintext 明文
     * @return
     */
    public static boolean matches(String encrypted, String plaintext,String salt) {
        return Objects.equals(encrypted,encode(plaintext,salt));
    }

    /**
     * 获取加密盐
     * @return
     */
    public static String getSalt() {
        return UUID.randomUUID().toString().replaceAll("-", "").substring(0, 20);
    }


    public static void main(String[] args) {
        System.out.println(encode("a123456","f318c7bb198f41dd8273"));
    }

}