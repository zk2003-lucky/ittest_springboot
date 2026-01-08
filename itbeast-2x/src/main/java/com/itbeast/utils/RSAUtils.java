package com.itbeast.utils;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.codec.binary.Base64;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

import javax.crypto.Cipher;
import java.security.*;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/**
 * rsa 加密的工具类
 *
 *  字符串格式的密钥在未在特殊说明情况下都为BASE64编码格式<br/>
 *  由于非对称加密速度极其缓慢，一般文件不使用它来加密而是使用对称加密，<br/>
 *  非对称加密算法可以用来对对称加密的密钥加密，这样保证密钥的安全也就保证了数据的安全
 */
@Slf4j
public class RSAUtils {

    /** 安全服务提供者 */
    private static final Provider PROVIDER = new BouncyCastleProvider();

    /** 密钥大小 */
    private static final int KEY_SIZE = 1024;

    public static final String KEY_ALGORITHM = "RSA";

    /**
     * 不可实例化
     */
    private RSAUtils() {
    }

    /**
     * 生成密钥对
     *
     * @return 密钥对
     */
    public static KeyPair generateKeyPair() {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", PROVIDER);
            keyPairGenerator.initialize(KEY_SIZE, new SecureRandom());
            return keyPairGenerator.generateKeyPair();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 加密
     *
     * @param publicKey
     *            公钥
     * @param data
     *            数据
     * @return 加密后的数据
     */
    public static byte[] encrypt(PublicKey publicKey, byte[] data) {
        try {
            Cipher cipher = Cipher.getInstance("RSA", PROVIDER);
            cipher.init(Cipher.ENCRYPT_MODE, publicKey);
            return cipher.doFinal(data);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 加密
     *
     * @param publicKey
     *            公钥
     * @param text
     *            字符串
     *
     * @return Base64编码字符串
     */
    public static String encrypt(PublicKey publicKey, String text) {
        byte[] data = encrypt(publicKey, text.getBytes());
        return data != null ? Base64.encodeBase64String(data) : null;
    }

    /**
     * 解密
     *            私钥
     * @param data
     *            数据
     * @return 解密后的数据
     */
    public static byte[] decrypt(String key, byte[] data) {
        try {
            PrivateKey privateKey = getPrivateKey(key);
            Cipher cipher = Cipher.getInstance("RSA", PROVIDER);
            cipher.init(Cipher.DECRYPT_MODE, privateKey);
            return cipher.doFinal(data);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * 密钥串转privateKey
     * @param keyStr
     * @return
     * @throws Exception
     */
    public static Key stringToPrivateKey(String keyStr) throws Exception {
        byte[] keyBytes=Base64.decodeBase64(keyStr);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance("RSA");
        return keyFactory.generatePrivate(keySpec);
    }

    //获取私钥
    private static PrivateKey getPrivateKey(String key) throws Exception {
        byte[] keyBytes;
        keyBytes = Base64.decodeBase64(key);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
        KeyFactory keyFactory = KeyFactory.getInstance(KEY_ALGORITHM);
        PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
        return privateKey;
    }


    /**
     * 私钥解密算法
     * @param cryptograph 密文
     * @return
     * @throws Exception
     */
    public static String decrypt(String privateKey,String cryptograph) throws Exception {
        Key key=stringToPrivateKey(privateKey);
        /** 得到Cipher对象对已用公钥加密的数据进行RSA解密 */
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] b1 = Base64.decodeBase64(cryptograph);
        /** 执行解密操作 */
        byte[] b = cipher.doFinal(b1);
        return new String(b);
    }

    /**
     * RSA公钥加密
     *
     * @param str
     *            加密字符串
     * @param publicKey
     *            公钥
     * @return 密文
     * @throws Exception
     *             加密过程中的异常信息
     */
    public static String encrypt( String str, String publicKey ) throws Exception{
        //base64编码的公钥
        byte[] decoded = Base64.decodeBase64(publicKey);
        RSAPublicKey pubKey = (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decoded));
        //RSA加密
        Cipher cipher = Cipher.getInstance("RSA");
        cipher.init(Cipher.ENCRYPT_MODE, pubKey);
        String outStr = Base64.encodeBase64String(cipher.doFinal(str.getBytes("UTF-8")));
        return outStr;
    }

    /**
     * <p>
     * 获取私钥
     * </p>
     * @return
     */
    public static String getPrivateKey(PrivateKey privateKey)  {
        return Base64.encodeBase64String(privateKey.getEncoded());
    }

    public static String getPublicKey(PublicKey publicKey) {
        return Base64.encodeBase64String(publicKey.getEncoded());
    }

    public static void main(String[] args) {
//        KeyPair keyPair = RSAUtils.generateKeyPair();
//        RSAPublicKey publicKey = (RSAPublicKey) keyPair.getPublic();
//        RSAPrivateKey privateKey = (RSAPrivateKey) keyPair.getPrivate();
//        String privateStringKey = RSAUtils.getPrivateKey(privateKey);
//        System.out.println("私钥："+RSAUtils.getPrivateKey(privateKey));
//        System.out.println("公钥："+RSAUtils.getPublicKey(publicKey));
        try {
            System.out.println(RSAUtils.decrypt("MIICeAIBADANBgkqhkiG9w0BAQEFAASCAmIwggJeAgEAAoGBAMRs3WRvsdOaQ9Qt7rpIL0giKk4+NmN8lSC1OMRdtFivUSxGiQUSC+Hw4meuKLgrkzJMNpFcCG4ggXhLZiPCs7Y32F1nQbEKEbMSrbTwL6es3f085W1qPPifG+ZnjIeAIL3M84DX1chzmtitmNn71TXICAPhnCK9yojq2epPn6U/AgMBAAECgYBUokuqUO4gLKH5NGleXmfw/reXyvqIV0+yLiNtiKqCY9fn6eR0CNiR28bRwZrN8AiWbXw9mZgQS3U9rc8urV/c7BWzTXeTCd62V6yCGckSLyfz0/HSthSNMhB8S1SEFIs3b6GHKOyRkviJhKygPSQ3fNLkTxqfOCU9V5Vqqu4kkQJBAO2jQWUhDEgOLW0JqeYXKUBKkJKW8lfF1PtBOHZf1GC6/ilXOaDu5IVl58VMFDeURNhJC43qYJnI51aztUMm85sCQQDTmmFCqwTzdfwiLdPA5+tpPQlgqMCEW0uv6iR4UfcpMeR06bFjlKQTP6cCm4ckZsIJ7LAJSr/1OQJ8EEip+SktAkEAgAfeGss0X7nrtXxoYgQGgJHr1F6pEKsQdZINBpHYzYjRmJpa/R7YVhqyRXUYy10BvnmUVRB6nUBFi0vlE9nvkwJBAMhym+PNobkHcTrncopwp95fRXzdHtHCsiYIhVe9PYc2jhX6MmIEspDRYWHk9tYSyYkhP3jt6H1h7eqcelkZgFkCQQCa4fIfJnIPWBMWgGHcIIl+cjh83j6ymhjz2U2ThX1zFXCNKTqNg5uEYQQnlFZQqs6KNhug0GaTx/BQwkSMDJxw","nAvPV+xADwUk+4Sxy8HXO+FNzdQeLqsSqQKTsNCLH+leEK2ghYl3s6oaTe4/bfrETYeUaS2SHJCBoVIze7qa1h5wPvtPg8tCYZdHmKSWcBGXW64wehJL4N1imLhxa0UfC+jK2+EfBr1WvkSVZzXfvjNWlghrXOn1DIGVy5/vADo="));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
