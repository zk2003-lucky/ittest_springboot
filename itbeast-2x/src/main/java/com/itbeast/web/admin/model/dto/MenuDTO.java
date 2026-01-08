package com.itbeast.web.admin.model.dto;

import com.itbeast.common.enums.MenuTypeEnum;
import com.itbeast.config.annotation.EnumAnnotation;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;
import org.apache.ibatis.annotations.Update;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/27
 */
@Data
public class MenuDTO {
    /**
     * id
     */
    @NotNull(message = "id不能为空",groups = {Update.class})
    private Long id;
    /**
     * 上级ID，一级菜单为0
     */
    @NotNull(message = "上级id不能为空")
    private Long parentId;
    /**
     * 菜单名称
     */
    @NotBlank(message = "菜单名称不能为空")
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
     * 菜单类型(1:目录；2:菜单；3:按钮)
     */
    @NotNull(message = "菜单类型不能为空")
    @EnumAnnotation(enumClass = MenuTypeEnum.class,message = "菜单类型(DIR:目录；MNU:菜单；BTN:按钮；)")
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

}
