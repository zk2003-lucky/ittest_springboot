package com.itbeast.web.admin.model.vo;

import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/15
 */
@Data
public class DeptDetailVO {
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

}
