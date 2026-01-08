package com.itbeast.web.admin.model.vo;

import com.itbeast.common.base.TreeNode;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/15
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DeptVO extends TreeNode<DeptVO> {

    /**
     * 部门名称
     */
    private String name;


    /**
     * 部门状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;

    /**
     * 显示顺序
     */
    private Integer sort;


    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;
}
