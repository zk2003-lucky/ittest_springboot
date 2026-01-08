package com.itbeast.config.cache;

import java.text.MessageFormat;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/15
 */
public class RedisKeys {

    /**
     * 管理后台
     * 获取在线用户key
     * @param uid
     * @return
     */
    public static String ADMIN_ONLINE_PREFIX="itbeast:admin:online-key";
    public static String getAdminOnlinePrefix(String uid){
        return MessageFormat.format("{0}:{1}",ADMIN_ONLINE_PREFIX,uid);
    }
    /**
     * 获取会员在线用户key
     * @param uid
     * @return
     */
    public static String MEMBER_ONLINE_PREFIX="itbeast:member:online-key";
    public static String getMemberOnlinePrefix(String uid){
        return MessageFormat.format("{0}:{1}",MEMBER_ONLINE_PREFIX,uid);
    }

    /**
     * 图文验证码token key
     */
    public static String getSendCaptchaKey(String key){
        return MessageFormat.format("itbeast:captcha-key:{0}",key);
    }


    public static String getSendOtpKey(String account){
        return MessageFormat.format("itbeast:otp-key:{0}",account);
    }
    /**
     * 数据字典缓存
     */
    public static Long DICT_TYPE_LIST_EXP=12L;
    public static String getDictTypeAllKey(){
        return "itbeast:cache:dict-type-all";
    }

    /**
     * 授权三方登录渠道列表缓存key
     */
    public static final String SOCIAL_CHANNEL_ENABLE_LIST_KEY="itbeast:cache:social-channel-enable-list";
    /**
     * 可授权登录渠道缓存过期时间
     */
    public static final Long SOCIAL_CHANNEL_ENABLE_LIST_KEY_EXP=12L;

    /**
     * 用户数据权限缓存
     */
    public static final String USER_DATA_SCOPE_KEY="itbeast:user-data-scope-key";
    public static String getUserDataScopeKey(Long userId){
        return MessageFormat.format("{0}:{1}",USER_DATA_SCOPE_KEY,String.valueOf(userId));
    }

    /**
     * 权限编码列表缓存key
     */
    public static final String USER_PERM_CACHE_KEY="itbeast:user-perm-key";
    public static final Long USER_PERM_CACHE_KEY_EXP=2L;
    public static String getUserPermCacheKey(Long userId){
        return MessageFormat.format("{0}:{1}",USER_PERM_CACHE_KEY,String.valueOf(userId));
    }

}
