package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.MetricEvaluation;
import com.itbeast.web.admin.model.vo.PerfMetricEvaluationVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 指标评分记录表(MetricEvaluation)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
public interface MetricEvaluationDao extends BaseMapper<MetricEvaluation> {


    List<PerfMetricEvaluationVO> getMetricEvaluationList(@Param("evaluationId")Long evaluationId, @Param("deptId")Long deptId,@Param("postId")Long postId);

    int batchInsertMetricEvaluation(@Param("list") List<MetricEvaluation> list);
}

