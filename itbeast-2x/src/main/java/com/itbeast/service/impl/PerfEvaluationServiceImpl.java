package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.converter.PerfEvaluationConverter;
import com.itbeast.dao.PerfEvaluationDao;
import com.itbeast.entity.Dept;
import com.itbeast.entity.PerfEvaluation;
import com.itbeast.entity.User;
import com.itbeast.service.*;
import com.itbeast.utils.TreeUtil;
import com.itbeast.web.admin.model.dto.PagePerfEvaluationDTO;
import com.itbeast.web.admin.model.dto.PerfEvaluationDTO;
import com.itbeast.web.admin.model.dto.PerfEvaluationDetailDTO;
import com.itbeast.web.admin.model.vo.PerfEvaluationDetailVO;
import com.itbeast.web.admin.model.vo.PerfEvaluationVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 考核记录表(PerfEvaluation)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Service
public class PerfEvaluationServiceImpl extends ServiceImpl<PerfEvaluationDao, PerfEvaluation> implements PerfEvaluationService {

    @Resource
    private MetricEvaluationService metricEvaluationService;
    @Resource
    private PerfMetricService perfMetricService;
    @Resource
    private UserService userService;
    @Resource
    private DeptService deptService;
    @Resource
    private PostService postService;


    @Override
    public PageResult<PerfEvaluationVO> pageQuery(PagePerfEvaluationDTO dto) {
        IPage<PerfEvaluation> result=  getBaseMapper().selectPage(new Page<>(dto.getCurrent(),dto.getSize()),
                new LambdaQueryWrapper<PerfEvaluation>()
                        .eq(StringUtils.hasLength(dto.getUsername()), PerfEvaluation::getUsername, dto.getUsername())
                        .eq(dto.getUserId()!=null, PerfEvaluation::getUserId, dto.getUserId())
                        .eq(dto.getPerfMonth()!=null, PerfEvaluation::getPerfMonth, dto.getPerfMonth())
                        .eq(PerfEvaluation::getIsDeleted, DeletedEnum.NO.getValue()).orderByDesc(PerfEvaluation::getGmtCreate));


        return PageResult.getPage(PerfEvaluationConverter.instance.perfEvaluationToPerfEvaluationVo(result.getRecords()), result.getTotal());
    }

    @Override
    public void remove(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        if (!remove(new LambdaQueryWrapper<PerfEvaluation>().in(PerfEvaluation::getId, ids))) {
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public PerfEvaluationDetailVO detail(Long id) {
        PerfEvaluation perfEvaluation = getById(id);
        if(perfEvaluation==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        PerfEvaluationDetailVO result = PerfEvaluationConverter.instance.perfEvaluationToPerfEvaluationDetailVO(perfEvaluation);
        result.setEvaluationVOList(metricEvaluationService.getPerfMetricEvaluation(result.getId(), result.getDeptId(), result.getPostId()));
        return result;
    }

    @Override
    public PerfEvaluationDetailVO detail(PerfEvaluationDetailDTO dto) {
        PerfEvaluation perfEvaluation = getOne(new LambdaQueryWrapper<PerfEvaluation>().eq(PerfEvaluation::getUserId, dto.getUserId()).eq(PerfEvaluation::getPerfMonth, dto.getPerfMonth()).eq(PerfEvaluation::getIsDeleted, DeletedEnum.NO.getValue()).last("limit 1"));
        if(perfEvaluation!=null){
            PerfEvaluationDetailVO result = PerfEvaluationConverter.instance.perfEvaluationToPerfEvaluationDetailVO(perfEvaluation);
            result.setEvaluationVOList(metricEvaluationService.getPerfMetricEvaluation(result.getId(), result.getDeptId(), result.getPostId()));
            return result;
        }
        User user = userService.getById(dto.getUserId());
        PerfEvaluationDetailVO perfEvaluationDetailVO  = PerfEvaluationConverter.instance.userToPerfEvaluationDetailVO(user);
        perfEvaluationDetailVO.setUserId(dto.getUserId());
        perfEvaluationDetailVO.setPerfMonth(dto.getPerfMonth());
        perfEvaluationDetailVO.setRealName(userService.getRealName(dto.getUserId()));
        //去除复制user表id
        perfEvaluationDetailVO.setId(null);
        perfEvaluationDetailVO.setEvaluationVOList(perfMetricService.getPerfMetricEvaluation(perfEvaluationDetailVO.getDeptId(), perfEvaluationDetailVO.getPostId()));
        return perfEvaluationDetailVO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createOrUpdate(PerfEvaluationDTO dto) {
        PerfEvaluation perfEvaluation = PerfEvaluationConverter.instance.perfEvaluationDTOToPerfEvaluation(dto);
        List<Dept> allList = deptService.list(new LambdaQueryWrapper<Dept>().select(Dept::getId, Dept::getParentId, Dept::getName).eq(Dept::getIsDeleted, DeletedEnum.NO.getValue()));
        perfEvaluation.setDeptName(TreeUtil.getDeptHierarchicalNameById(allList, dto.getDeptId()));
        perfEvaluation.setPostName(postService.getPostName(dto.getPostId()));
        if(dto.getId()==null){
            if(save(perfEvaluation)){
                //保存指标评分记录
                metricEvaluationService.batchInsertPerfMetricEvaluation(perfEvaluation.getId(),dto.getMetricList());
            }
        }else {
            if(updateById(perfEvaluation)){
                //保存指标评分记录
                metricEvaluationService.batchInsertPerfMetricEvaluation(perfEvaluation.getId(),dto.getMetricList());
            }
        }
    }
}

