package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 绩效指标表(PerfMetric)表实体类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Data
@TableName("perf_metric")
public class PerfMetric  {

    /**
     * 主键 
     */
    private Long id;
    /**
     * 绩效项目ID
     */
    private Long projectId;
    /**
     * 指标名称
     */
    private String metricName;
    /**
     * 指标目标值
     */
    private Integer targetValue;
    /**
     * 角色状态（DISABLE:禁用；ENABLE:启用）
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
