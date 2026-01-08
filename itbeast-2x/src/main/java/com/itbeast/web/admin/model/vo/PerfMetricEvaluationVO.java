package com.itbeast.web.admin.model.vo;

import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/3/3
 */
@Data
public class PerfMetricEvaluationVO {


    /**
     * 指标ID
     */
    private Long metricId;
    /**
     * 指标名称
     */
    private String metricName;

    /**
     * 指标目标值
     */
    private Integer targetValue;
    /**
     * 评分
     */
    private Integer score;
}
