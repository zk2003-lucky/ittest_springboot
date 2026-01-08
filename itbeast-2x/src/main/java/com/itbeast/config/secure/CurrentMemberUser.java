package com.itbeast.config.secure;

import com.itbeast.config.cache.MemberUserInfo;
import com.itbeast.config.cache.RedisCache;
import com.itbeast.config.cache.RedisKeys;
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
public class CurrentMemberUser {
    @Resource
    private RedisCache redisCache;


    /**
     * 前台用户
     * 通过缓存获取会员用户信息
     * @param uid
     * @return
     */
    public MemberUserInfo getMemberUserInfo(String uid){
        return redisCache.getCacheObject(RedisKeys.getMemberOnlinePrefix(uid), MemberUserInfo.class);
    }


    /**
     * 管理后台
     * 获取当前登录用户id
     * @return
     */
    public Long getUserId(){
        MemberUserInfo userInfo= null;
        try {
            userInfo = getMemberUserInfo(WebUtil.getTokenUid());
        } catch (Exception e) {
            log.error("currentUser getUserId error:{}",e.getMessage(),e);
        }
        return userInfo==null?null:userInfo.getId();
    }

}
