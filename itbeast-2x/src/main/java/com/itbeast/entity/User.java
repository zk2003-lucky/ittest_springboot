package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 系统用户信息表(User)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:56
 */
@Data
@TableName("user")
public class User  {

    /**
     * id
     */
    private Long id;
    /**
     * 账号
     */
    private String username;
    /**
     * 密码
     */
    private String password;
    /**
     * 加密盐值
     */
    private String salt;
    /**
     * 昵称
     */
    private String nickName;
    /**
     * 姓名
     */
    private String realName;
    /**
     * 头像
     */
    private String avatar;
    /**
     * 性别   M：男   F：女  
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
     * 部门ID
     */
    private Long deptId;

    /**
     * 岗位ID
     */
    private Long postId;
    /**
     * 超级管理员   OA：普通管理员   SA：系统管理员
     */
    private String userType;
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
     * 登录类型(app、h5、web)
     */
    private String loginType;
    /**
     * 注册地
     */
    private String registerLocation;
    /**
     * 浏览器
     */
    private String browser;
    /**
     * 浏览器版本号
     */
    private String browserVersion;
    /**
     * 操作人系统
     */
    private String os;
    /**
     * 状态 （DISABLE:禁用；ENABLE:启用）
     */
    private String status;
    /**
     * 逻辑删除标识(N-未删除；Y-已删除)
     */
    private String isDeleted;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;
    /**
     * 创建者
     */
    private Long creator;
    /**
     * 更新者
     */
    private Long updater;

    
}
