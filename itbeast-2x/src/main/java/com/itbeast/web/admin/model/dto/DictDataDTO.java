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
public class DictDataDTO {
    /**
     * 主键
     */
    @NotNull(groups = {Update.class},message = "id不能为空")
    private Long id;

    /**
     * 字典标签名称
     */
    @NotBlank(message = "字典标签名称不能为空")
    private String dictLabel;
    /**
     * 字典标签值
     */
    @NotBlank(message = "字典标签值不能为空")
    private String dictValue;

    /**
     * 数据字典编码
     */
    @NotBlank(message = "数据字典编码不能为空")
    private String dictCode;

    /**
     * 字典标签状态
     */
    private String status;

    /**
     * 字典标签备注
     */
    private String remark;



}
