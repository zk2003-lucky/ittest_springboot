package com.itbeast.web.admin.model.dto;

import com.itbeast.config.validator.group.Update;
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
public class RoleDTO {

    @NotNull(groups = {
            Update.class
    },message = "id不能为空")
    private Long id;

    @NotBlank(message = "角色名称不能为空")
    private String name;

    private String remark;

    private String isDefault;

    @NotBlank(message = "状态不能为空")
    private String status;

    @NotNull(message = "授权菜单id集合")
    private List<Long> menuIds;
}
