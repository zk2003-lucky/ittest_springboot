package com.itbeast.web.admin.model.vo;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Data
public class RoleDetailVO {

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
    @NotBlank(message = "状态不能为空")
    private String status;

    @NotNull(message = "授权菜单id集合")
    private List<Long> menuIds;

}
