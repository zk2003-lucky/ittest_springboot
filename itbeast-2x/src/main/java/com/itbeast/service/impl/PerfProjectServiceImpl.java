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
import com.itbeast.converter.PerfProjectConverter;
import com.itbeast.dao.PerfProjectDao;
import com.itbeast.entity.Dept;
import com.itbeast.entity.PerfMetric;
import com.itbeast.entity.PerfProject;
import com.itbeast.service.DeptService;
import com.itbeast.service.PerfMetricService;
import com.itbeast.service.PerfProjectService;
import com.itbeast.service.PostService;
import com.itbeast.utils.TreeUtil;
import com.itbeast.web.admin.model.dto.PagePerfProjectDTO;
import com.itbeast.web.admin.model.dto.PerfProjectDTO;
import com.itbeast.web.admin.model.vo.PerfProjectDetailVO;
import com.itbeast.web.admin.model.vo.PerfProjectVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 绩效项目表(PerfProject)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Service
public class PerfProjectServiceImpl extends ServiceImpl<PerfProjectDao, PerfProject> implements PerfProjectService {
    @Resource
    private CurrentAdminUser currentAdminUser;
    @Resource
    private PerfMetricService perfMetricService;
    @Resource
    private DeptService deptService;
    @Resource
    private PostService postService;
    @Override
    public PageResult<PerfProjectVO> pageQuery(PagePerfProjectDTO dto) {
        IPage<PerfProject> result=  getBaseMapper().selectPage(new Page<>(dto.getCurrent(),dto.getSize()),
                new LambdaQueryWrapper<PerfProject>()
                        .like(StringUtils.hasLength(dto.getName()), PerfProject::getName,dto.getName())
                        .eq(PerfProject::getIsDeleted, DeletedEnum.NO.getValue()));
        List<Dept> allList = deptService.list(new LambdaQueryWrapper<Dept>().select(Dept::getId, Dept::getParentId, Dept::getName).eq(Dept::getIsDeleted, DeletedEnum.NO.getValue()));
        return PageResult.getPage(PerfProjectConverter.instance.perfProjectToPerfProjectVo(result.getRecords()).stream().filter(item->{
            item.setDeptName(TreeUtil.getDeptHierarchicalNameById(allList, item.getDeptId()));
            item.setPostName(postService.getPostName(item.getPostId()));
            return true;
        }).collect(Collectors.toList()), result.getTotal());
    }

    @Override
    public void save(PerfProjectDTO dto) {
        if(getOne(new LambdaQueryWrapper<PerfProject>().select(PerfProject::getId).eq(PerfProject::getDeptId,dto.getDeptId()).eq(PerfProject::getPostId,dto.getPostId()).eq(PerfProject::getIsDeleted,DeletedEnum.NO.getValue()).last("limit 1"))!=null){
            throw new BizException(ResponseCode.PERF_PROJECT_EXIST);
        }
        PerfProject perfProject=PerfProjectConverter.instance.perfProjectToPerfProject(dto);
        perfProject.setCreator(currentAdminUser.getUserId());
        if(!save(perfProject)){
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public void update(PerfProjectDTO dto) {
        if(getOne(new LambdaQueryWrapper<PerfProject>().select(PerfProject::getId).ne(dto.getId() != null, PerfProject::getId, dto.getId()).eq(PerfProject::getDeptId,dto.getDeptId()).eq(PerfProject::getPostId,dto.getPostId()).eq(PerfProject::getIsDeleted,DeletedEnum.NO.getValue()).last("limit 1"))!=null){
            throw new BizException(ResponseCode.PERF_PROJECT_EXIST);
        }
        PerfProject perfProject=PerfProjectConverter.instance.perfProjectToPerfProject(dto);
        perfProject.setUpdater(currentAdminUser.getUserId());
        if(!updateById(perfProject)){
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public void remove(List<Long> ids) {
        if(ids==null||ids.isEmpty()){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        PerfProject perfProject=new PerfProject();
        perfProject.setIsDeleted(DeletedEnum.YES.getValue());
        perfProject.setUpdater(currentAdminUser.getUserId());
        if(!update(perfProject,new LambdaQueryWrapper<PerfProject>().in(PerfProject::getId,ids))){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        //删除绩效项目指标
        perfMetricService.remove(new LambdaQueryWrapper<PerfMetric>().in(PerfMetric::getProjectId, ids));
    }

    @Override
    public PerfProjectDetailVO detail(Long id) {
        PerfProject project = getById(id);
        return PerfProjectConverter.instance.perfProjectToPerfProjectDetailVo(project);
    }
}

