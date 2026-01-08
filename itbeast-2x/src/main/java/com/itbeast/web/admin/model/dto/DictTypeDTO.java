package com.itbeast.web.admin.model.dto;


import com.itbeast.config.validator.group.Update;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;


/**
 * 字典类型表(SysDictType)表实体类
 *
 * @author 李欣锐
 * @since 2023-11-10 22:47:34
 */
@Data
public class DictTypeDTO {
    /**
     * 主键
     */
    @NotNull(groups = {Update.class},message = "id不能为空")
    private Long id;

    /**
     * 类型名称
     */
    @NotBlank(message = "类型名称不能为空")
    private String dictName;

    /**
     * 类型编码
     */
    @NotBlank(message = "类型编码不能为空")
    private String dictCode;

    /**
     * 数据字典状态
     */
    private String status;

    /**
     * 备注
     */
    private String remark;



}
