package com.itbeast.web.admin.model.vo;

import lombok.Data;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/17
 */
@Data
public class UserDetailVO {
    /**
     * id
     */
    private Long id;


    /**
     * 部门id
     */
    private Long deptId;
    /**
     * 账号
     */
    private String username;
    /**
     * 姓名
     */
    private String realName;

    /**
     * 头像
     */
    private String avatar;
    /**
     * 性别   0：男   1：女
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
     * 部门状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;

    private List<RoleOptionVO> roles;
    private List<Long> roleIds;
    /**
     * 岗位ID
     */
    private Long postId;




}
