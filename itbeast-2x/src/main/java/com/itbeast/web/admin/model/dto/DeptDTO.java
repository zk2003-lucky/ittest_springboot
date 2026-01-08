package com.itbeast.web.admin.model.dto;


import com.itbeast.config.validator.group.Update;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/15
 */
@Data
public class DeptDTO {
    /**
     * id
     */
    @NotNull(groups = {
            Update.class
    },message = "id不能为空")
    private Long id;
    /**
     * 部门名称
     */
    @NotBlank(message = "部门名称不能为空")
    private String name;
    /**
     * 显示顺序
     */
    private Integer sort;
    /**
     * 父部门id
     */
    @NotNull(message = "上级部门必须选择")
    private Long parentId;

    /**
     * 部门状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;

}
