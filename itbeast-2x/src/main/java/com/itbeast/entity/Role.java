package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 角色表(Role)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Data
@TableName("role")
public class Role  {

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
     * 是否默认（Y:是；N:否）
     */
    private String isDefault;

    /**
     * 角色状态（DISABLE:禁用；ENABLE:启用）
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
