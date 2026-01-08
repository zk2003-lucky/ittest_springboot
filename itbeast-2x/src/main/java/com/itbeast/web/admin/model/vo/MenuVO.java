package com.itbeast.web.admin.model.vo;

import com.itbeast.common.base.TreeNode;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MenuVO extends TreeNode<MenuVO> {


    /**
     * 菜单名称
     */
    private String name;
    /**
     * 路由路径/按钮接口url/或者外部地址
     */
    private String path;
    /**
     * 路由组件实际路径
     */
    private String component;
    /**
     * 授权标识
     */
    private String perm;
    /**
     * 菜单类型(DIR:目录；MNU:菜单；BTN:按钮；)
     */
    private String type;
    /**
     * 显示顺序
     */
    private Integer sort;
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
    /**
     * 状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;



}
