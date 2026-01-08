package com.itbeast.web.admin.model.vo;


import lombok.Data;

import java.time.LocalDateTime;

/**
 * 字典类型表(SysDictType)表实体类
 *
 * @author 李欣锐
 * @since 2023-11-10 22:47:34
 */
@Data
public class DictDataDetailVO {

    /**
     * 主键
     */
    private Long id;
    /**
     * 字典类型编码
     */
    private String dictCode;
    /**
     * 字典标签
     */
    private String dictLabel;
    /**
     * 标签值
     */
    private String dictValue;
    /**
     * 数据字典状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;
    /**
     * 备注
     */
    private String remark;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;
}
