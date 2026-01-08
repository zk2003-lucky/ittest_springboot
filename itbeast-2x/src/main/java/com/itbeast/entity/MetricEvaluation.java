package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 指标评分记录表(MetricEvaluation)表实体类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Data
@TableName("metric_evaluation")
public class MetricEvaluation  {

    /**
     * id
     */
    private Long id;
    /**
     * 考核记录ID
     */
    private Long evaluationId;
    /**
     * 指标ID
     */
    private Long metricId;
    /**
     * 评分
     */
    private Integer score;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 创建者
     */
    private Long creator;

    
}
