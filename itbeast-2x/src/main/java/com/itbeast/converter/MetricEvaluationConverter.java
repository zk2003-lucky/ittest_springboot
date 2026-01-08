package com.itbeast.converter;

import com.itbeast.entity.MetricEvaluation;
import com.itbeast.web.admin.model.vo.PerfMetricEvaluationVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MetricEvaluationConverter {

    MetricEvaluationConverter instance= Mappers.getMapper(MetricEvaluationConverter.class);

    List<PerfMetricEvaluationVO> metricEvaluationToPerfMetricEvaluationVO(List<MetricEvaluation> list);
}
