package com.itbeast.web.admin.model.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 *
 * @author 李欣锐
 * @since 2024-07-15 17:08:49
 */
@Data
public class ProfileVO {

    /**
     * id
     */
    private Long id;


    /**
     * 用户名
     */
    private String username;
    /**
     * 昵称
     */
    private String nickName;
    /**
     * 昵称
     */
    private String realName;
    /**
     * 头像
     */
    private String avatar;
    /**
     * 性别   0：男   1：女   2：未知
     */
    private String gender;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 手机号
     */
    private String phone;
    /**
     * 所属角色(多个','隔开)
     */
    private String roleName;
    /**
     * 所属部门(多个'/'隔开)
     */
    private String deptName;

    /**
     * 最后登录ip
     */
    private String loginIp;
    /**
     * 登录地
     */
    private String loginLocation;
    /**
     * 最后登录时间
     */
    private LocalDateTime loginLastTime;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

}