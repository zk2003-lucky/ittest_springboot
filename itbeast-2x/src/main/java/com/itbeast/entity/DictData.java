package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 字典数据表(DictData)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:54
 */
@Data
@TableName("dict_data")
public class DictData  {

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
     * 数据字典标签状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;
    /**
     * 备注
     */
    private String remark;
    /**
     * 逻辑删除标识(N-未删除；Y-已删除)
     */
    private String isDeleted;
    /**
     * 创建者
     */
    private Long creator;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新者
     */
    private Long updater;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

    
}
