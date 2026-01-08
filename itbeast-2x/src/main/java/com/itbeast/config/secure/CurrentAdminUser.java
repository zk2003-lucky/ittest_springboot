package com.itbeast.config.secure;

import com.itbeast.common.enums.SuperAdminEnum;
import com.itbeast.config.cache.RedisCache;
import com.itbeast.config.cache.RedisKeys;
import com.itbeast.config.cache.UserInfo;
import com.itbeast.config.properties.ItBeastProperties;
import com.itbeast.utils.WebUtil;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/16
 */
@Component
@Slf4j
public class CurrentAdminUser {
    @Resource
    private RedisCache redisCache;
    @Resource
    private ItBeastProperties itBeastProperties;


    /**
     * 管理后台
     * 通过缓存获取用户信息
     * @param uid
     * @return
     */
    public UserInfo getUserInfo(String uid){
        return redisCache.getCacheObject(RedisKeys.getAdminOnlinePrefix(uid), UserInfo.class);
    }



    /**
     * 管理后台
     * 判断当前登录用户是否是超级管理员
     * @return
     */
    public boolean checkSuperAccount(){
        UserInfo userInfo=getUserInfo(WebUtil.getTokenUid());
        return SuperAdminEnum.SA.getValue().equals(userInfo.getUserType())|| itBeastProperties.getSuperAccount().stream().anyMatch(account-> account.equals(userInfo.getId()));
    }

    /**
     * 管理后台
     * 获取当前登录用户id
     * @return
     */
    public Long getUserId(){
        UserInfo userInfo= null;
        try {
            userInfo = getUserInfo(WebUtil.getTokenUid());
        } catch (Exception e) {
            log.error("currentUser getUserId error:{}",e.getMessage(),e);
        }
        return userInfo==null?null:userInfo.getId();
    }

}
