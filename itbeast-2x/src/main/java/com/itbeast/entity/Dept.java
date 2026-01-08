package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 部门表(Dept)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:53
 */
@Data
@TableName("dept")
public class Dept  {

    /**
     * id
     */
    private Long id;
    /**
     * 部门名称
     */
    private String name;
    /**
     * 父部门id
     */
    private Long parentId;

    /**
     * 显示顺序
     */
    private Integer sort;

    /**
     * 部门状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;
    /**
     * 逻辑删除标识(N-未删除；Y-已删除)
     */
    private String isDeleted;
    /**
     * 创建者
     */
    private Long creator;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新者
     */
    private Long updater;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

    
}
