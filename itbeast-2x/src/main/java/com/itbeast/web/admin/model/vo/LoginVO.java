package com.itbeast.web.admin.model.vo;

import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/2
 */
@Data
public class LoginVO {
    /**
     * 用户id
     */
    private Long id;
    /**
     * 业务token
     */
    private String accessToken;
    /**
     * 刷新token
     */
    private String refreshToken;
    /**
     * 工号
     */
    private String username;
    /**
     * 工号
     */
    private String realName;
    /**
     * 头像
     */
    private String avatar;


}
