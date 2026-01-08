package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.entity.MetricEvaluation;
import com.itbeast.web.admin.model.dto.PerfMetricEvaluationDTO;
import com.itbeast.web.admin.model.vo.PerfMetricEvaluationVO;

import java.util.List;

/**
 * 指标评分记录表(MetricEvaluation)表服务接口
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
public interface MetricEvaluationService extends IService<MetricEvaluation> {


    List<PerfMetricEvaluationVO> getPerfMetricEvaluation(Long evaluationId,Long deptId,Long postId);

    void batchInsertPerfMetricEvaluation(Long evaluationId,List<PerfMetricEvaluationDTO> list);
}

