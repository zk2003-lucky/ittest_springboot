package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 菜单管理(Menu)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Data
@TableName("menu")
public class Menu  {

    /**
     * id
     */
    private Long id;
    /**
     * 上级ID，一级菜单为0
     */
    private Long parentId;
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
