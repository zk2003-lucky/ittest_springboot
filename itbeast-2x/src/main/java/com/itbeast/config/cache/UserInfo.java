package com.itbeast.config.cache;

import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/16
 */
@Data
public class UserInfo {
    /**
     * id
     */
    private Long id;
    /**
     * 账号
     */
    private String username;
    /**
     * 头像
     */
    private String avatar;
    /**
     * 性别   0：男   1：女   2：未知
     */
    private Integer gender;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 超级管理员   OA：否   SA：是
     */
    private String userType;

    /**
     * 昵称
     */
    private String nickName;
}
