package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.PerfMetric;
import com.itbeast.web.admin.model.vo.PerfMetricEvaluationVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 绩效指标表(PerfMetric)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
public interface PerfMetricDao extends BaseMapper<PerfMetric> {
    List<PerfMetricEvaluationVO> getMetricEvaluationList(@Param("deptId")Long deptId, @Param("postId")Long postId);
}

