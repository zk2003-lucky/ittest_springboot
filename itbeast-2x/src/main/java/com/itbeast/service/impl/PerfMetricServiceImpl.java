package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.secure.CurrentAdminUser;
import com.itbeast.converter.PerfMetricConverter;
import com.itbeast.dao.PerfMetricDao;
import com.itbeast.entity.PerfMetric;
import com.itbeast.service.PerfMetricService;
import com.itbeast.web.admin.model.dto.PagePerfMetricDTO;
import com.itbeast.web.admin.model.dto.PerfMetricDTO;
import com.itbeast.web.admin.model.vo.PerfMetricDetailVO;
import com.itbeast.web.admin.model.vo.PerfMetricEvaluationVO;
import com.itbeast.web.admin.model.vo.PerfMetricVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 绩效指标表(PerfMetric)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Service
public class PerfMetricServiceImpl extends ServiceImpl<PerfMetricDao, PerfMetric> implements PerfMetricService {

    @Resource
    private CurrentAdminUser currentAdminUser;
    @Override
    public void remove(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        if (!remove(new LambdaQueryWrapper<PerfMetric>().in(PerfMetric::getId, ids))) {
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public void save(PerfMetricDTO dto) {
        PerfMetric perfMetric=PerfMetricConverter.instance.perfMetricDtoToPerfMetric(dto);
        perfMetric.setCreator(currentAdminUser.getUserId());
        if(!save(perfMetric)){
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public void update(PerfMetricDTO dto) {
        PerfMetric perfMetric=PerfMetricConverter.instance.perfMetricDtoToPerfMetric(dto);
        perfMetric.setUpdater(currentAdminUser.getUserId());
        if(!updateById(perfMetric)){
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public PerfMetricDetailVO detail(Long id) {
        PerfMetric perfMetric = getById(id);
        return PerfMetricConverter.instance.perfMetricToPerfMetricDetailVo(perfMetric);
    }

    @Override
    public List<PerfMetricVO> perfMetricList(Long projectId) {
        List<PerfMetric> list = lambdaQuery().eq(PerfMetric::getProjectId, projectId).eq(PerfMetric::getIsDeleted, DeletedEnum.NO.getValue()).list();
        return PerfMetricConverter.instance.perfMetricToPerfMetricVo(list);
    }

    @Override
    public PageResult<PerfMetricVO> pageQuery(PagePerfMetricDTO dto) {
        IPage<PerfMetric> result=  getBaseMapper().selectPage(new Page<>(dto.getCurrent(),dto.getSize()),
                new LambdaQueryWrapper<PerfMetric>()
                        .eq(dto.getProjectId()!=null, PerfMetric::getProjectId, dto.getProjectId())
                        .eq(dto.getStatus()!=null, PerfMetric::getStatus, dto.getStatus())
                        .eq(PerfMetric::getIsDeleted, DeletedEnum.NO.getValue()));


        return PageResult.getPage(PerfMetricConverter.instance.perfMetricToPerfMetricVo(result.getRecords()), result.getTotal());
    }

    @Override
    public List<PerfMetricEvaluationVO> getPerfMetricEvaluation(Long deptId, Long postId) {
        return getBaseMapper().getMetricEvaluationList(deptId,postId);
    }
}

