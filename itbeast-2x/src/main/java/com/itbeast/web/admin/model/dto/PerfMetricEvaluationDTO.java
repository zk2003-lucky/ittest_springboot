package com.itbeast.web.admin.model.dto;

import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/3/3
 */
@Data
public class PerfMetricEvaluationDTO {


    /**
     * 指标ID
     */
    private Long metricId;

    /**
     * 评分
     */
    private Integer score;
}
