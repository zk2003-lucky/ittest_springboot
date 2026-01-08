package com.itbeast.common.base;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/28
 */
@Data
public class BaseEntity {
    /**
     * 更新者
     */
    @TableField(fill = FieldFill.UPDATE)
    private Long updater;

    /**
     * 创建者
     */
    @TableField(fill = FieldFill.INSERT)
    private Long creator;

    /**
     * 逻辑删除标识(0-未删除；1-已删除)
     */
    private Boolean deleted;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;
}
