package com.itbeast.web.admin.model.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Data
public class RoleVO {
    /**
     * id
     */
    private Long id;
    /**
     * 角色名称
     */
    private String name;
    /**
     * 备注
     */
    private String remark;


    /**
     * 角色状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;


    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

}
