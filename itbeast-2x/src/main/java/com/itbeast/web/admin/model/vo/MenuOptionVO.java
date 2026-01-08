package com.itbeast.web.admin.model.vo;

import com.itbeast.common.base.TreeNode;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/28
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MenuOptionVO extends TreeNode<MenuOptionVO> {
    private String name;
}
