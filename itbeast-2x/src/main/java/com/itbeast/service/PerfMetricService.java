package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.PerfMetric;
import com.itbeast.web.admin.model.dto.PagePerfMetricDTO;
import com.itbeast.web.admin.model.dto.PerfMetricDTO;
import com.itbeast.web.admin.model.vo.PerfMetricDetailVO;
import com.itbeast.web.admin.model.vo.PerfMetricEvaluationVO;
import com.itbeast.web.admin.model.vo.PerfMetricVO;

import java.util.List;

/**
 * 绩效指标表(PerfMetric)表服务接口
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
public interface PerfMetricService extends IService<PerfMetric> {

    void remove(List<Long> ids);

    void save(PerfMetricDTO dto);

    void update(PerfMetricDTO dto);

    PerfMetricDetailVO detail(Long id);

    List<PerfMetricVO> perfMetricList(Long projectId);

    PageResult<PerfMetricVO> pageQuery(PagePerfMetricDTO dto);

    List<PerfMetricEvaluationVO> getPerfMetricEvaluation( Long deptId, Long postId);
}

