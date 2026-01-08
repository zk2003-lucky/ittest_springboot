package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.PerfEvaluation;
import com.itbeast.web.admin.model.dto.PagePerfEvaluationDTO;
import com.itbeast.web.admin.model.dto.PerfEvaluationDTO;
import com.itbeast.web.admin.model.dto.PerfEvaluationDetailDTO;
import com.itbeast.web.admin.model.vo.PerfEvaluationDetailVO;
import com.itbeast.web.admin.model.vo.PerfEvaluationVO;

import java.util.List;

/**
 * 考核记录表(PerfEvaluation)表服务接口
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
public interface PerfEvaluationService extends IService<PerfEvaluation> {

    PageResult<PerfEvaluationVO> pageQuery(PagePerfEvaluationDTO dto);

    void remove(List<Long> ids);

    PerfEvaluationDetailVO detail(Long id);

    PerfEvaluationDetailVO detail(PerfEvaluationDetailDTO dto);

    void createOrUpdate(PerfEvaluationDTO dto);
}

