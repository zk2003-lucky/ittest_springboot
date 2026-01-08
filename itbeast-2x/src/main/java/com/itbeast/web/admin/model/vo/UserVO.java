package com.itbeast.web.admin.model.vo;

import lombok.Data;

import java.util.Date;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/15
 */
@Data
public class UserVO {
    /**
     * id
     */
    private Long id;

    /**
     * 头像
     */
    private String avatar;
    /**
     * 工号
     */
    private String username;
    /**
     * 姓名
     */
    private String realName;
    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 所属部门名称
     */
    private String deptName;
    /**
     * 岗位id
     */
    private Long postId;
    /**
     * 岗位名称
     */
    private String postName;


    /**
     * 邮箱
     */
    private String email;
    /**
     * 手机号
     */
    private String phone;

    /**
     * 状态  0：锁定   1：正常
     */
    private String status;


    /**
     * 创建时间
     */
    private Date gmtCreate;
    /**
     * 更新时间
     */
    private Date gmtModified;

}
