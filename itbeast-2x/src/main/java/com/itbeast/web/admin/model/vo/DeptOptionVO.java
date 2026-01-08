package com.itbeast.web.admin.model.vo;

import com.itbeast.common.base.TreeNode;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/15
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DeptOptionVO extends TreeNode<DeptOptionVO> {
    private String name;
}
