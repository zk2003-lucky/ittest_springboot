package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.secure.CurrentAdminUser;
import com.itbeast.dao.MetricEvaluationDao;
import com.itbeast.entity.MetricEvaluation;
import com.itbeast.service.MetricEvaluationService;
import com.itbeast.web.admin.model.dto.PerfMetricEvaluationDTO;
import com.itbeast.web.admin.model.vo.PerfMetricEvaluationVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 指标评分记录表(MetricEvaluation)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Service
public class MetricEvaluationServiceImpl extends ServiceImpl<MetricEvaluationDao, MetricEvaluation> implements MetricEvaluationService {

    @Resource
    private CurrentAdminUser currentAdminUser;
    @Override
    public List<PerfMetricEvaluationVO> getPerfMetricEvaluation(Long evaluationId, Long deptId, Long postId) {
        return getBaseMapper().getMetricEvaluationList(evaluationId, deptId, postId);
    }

    @Override
    public void batchInsertPerfMetricEvaluation(Long evaluationId, List<PerfMetricEvaluationDTO> list) {
        //先删除
        remove(new LambdaQueryWrapper<MetricEvaluation>().eq(MetricEvaluation::getEvaluationId,evaluationId));
        List<MetricEvaluation> batchInsert=new ArrayList<>();
        list.forEach(item->{
            MetricEvaluation metricEvaluation = new MetricEvaluation();
            metricEvaluation.setCreator(currentAdminUser.getUserId());
            metricEvaluation.setEvaluationId(evaluationId);
            metricEvaluation.setMetricId(item.getMetricId());
            metricEvaluation.setScore(item.getScore());
           batchInsert.add(metricEvaluation);
        });
        if(!batchInsert.isEmpty()){
            if(!SqlHelper.retBool(getBaseMapper().batchInsertMetricEvaluation(batchInsert))){
                throw new BizException(ResponseCode.OPERATION_ERROR);
            }
        }
    }
}

