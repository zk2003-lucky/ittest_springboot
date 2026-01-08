package com.itbeast.web.admin.model.vo;

import com.itbeast.common.base.TreeNode;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/20
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class NavMenuVO extends TreeNode<NavMenuVO> {

    /**
     * 菜单名称
     */
    private String name;

    /**
     * 菜单路由地址
     */
    private String path;

    /**
     * 菜单路由组件路径
     */
    private String component;

    /**
     * 菜单图标
     */
    private String icon;


    /**
     * 打开方式  INNER：内部   OUTSIDE：外部
     */
    private String openWith;
    /**
     * 是否缓存(Y:缓存,N:不缓存)
     */
    private String isCache;
    /**
     * 是否总固定在tab(N:是,Y：否)
     */
    private String isFixed;
}
