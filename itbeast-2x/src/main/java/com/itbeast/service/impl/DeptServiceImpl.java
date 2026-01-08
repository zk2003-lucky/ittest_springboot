package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.constants.SystemConstant;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.converter.DeptConverter;
import com.itbeast.dao.DeptDao;
import com.itbeast.entity.Dept;
import com.itbeast.service.DeptService;
import com.itbeast.utils.TreeUtil;
import com.itbeast.web.admin.model.dto.DeptDTO;
import com.itbeast.web.admin.model.dto.DeptQueryDTO;
import com.itbeast.web.admin.model.vo.DeptDetailVO;
import com.itbeast.web.admin.model.vo.DeptOptionVO;
import com.itbeast.web.admin.model.vo.DeptVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * 部门表(Dept)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:54
 */
@Service
public class DeptServiceImpl extends ServiceImpl<DeptDao, Dept> implements DeptService {

    @Override
    public List<DeptVO> listData(DeptQueryDTO dto) {
        List<Dept> list = list(new LambdaQueryWrapper<Dept>().like(StringUtils.hasLength(dto.getName()), Dept::getName, dto.getName())
                .eq(StringUtils.hasLength(dto.getStatus()), Dept::getStatus, dto.getStatus())
                .eq(Dept::getIsDeleted, DeletedEnum.NO.getValue())
                .orderByDesc(Dept::getGmtCreate)
        );
        return TreeUtil.buildTree(DeptConverter.instance.deptToDeptVo(list));
    }

    @Override
    public void save(DeptDTO dto) {
        Dept dept = DeptConverter.instance.deptDtoToDept(dto);
        if (!save(dept)) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public DeptDetailVO detail(Long deptId) {
        Dept dept = getById(deptId);
        if (dept == null) {
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        return DeptConverter.instance.deptToDeptDetailVO(dept);
    }

    @Override
    public void update(DeptDTO dto) {
        Dept dept = DeptConverter.instance.deptDtoToDept(dto);
        if (!updateById(dept)) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public void remove(Long deptId) {
        Dept dept=getById(deptId);
        if(dept==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        //存储所有要删除的id
        List<Long> idList = new ArrayList<>();
        //获得所有需要删除的id
        selectChildListById(deptId, idList);
        //添加删除的节点id
        idList.add(deptId);
        Dept updateDept=new Dept();
        updateDept.setIsDeleted(DeletedEnum.YES.getValue());
        baseMapper.update(updateDept,new LambdaQueryWrapper<Dept>().in(Dept::getId,idList));
    }

    /**
     * 递归通过跟节点id获取所有子节点数据
     *
     * @param rootId     跟节点id
     * @param idList     子节点id集合
     */
    public void selectChildListById(Long rootId, List<Long> idList) {
        //查询数据库pid等于id的数据
        List<Dept> childList = baseMapper.selectList(new LambdaQueryWrapper<Dept>().eq(Dept::getParentId, rootId).select(Dept::getId));
        //递归查询下一级id,同时将上一次查询结果添加到list集合
        childList.forEach(menu -> {
            idList.add(menu.getId());
            selectChildListById(menu.getId(), idList);
        });
    }

    @Override
    public List<DeptOptionVO> options(Long id, boolean includeRoot) {
        Dept root=new Dept();
        root.setId(SystemConstant.DEFAULT_ID);
        root.setName(SystemConstant.DEFAULT_NAME);
        List<Dept> result;
        List<Long> ids=new ArrayList<>();
        if(id!=null){
            selectChildListById(id,ids);
        }
        result=list(new LambdaQueryWrapper<Dept>().select(Dept::getId,Dept::getParentId,Dept::getName).notIn(!ids.isEmpty(),Dept::getId,ids).eq(Dept::getIsDeleted,DeletedEnum.NO.getValue()).orderByDesc(Dept::getGmtCreate));
        if(includeRoot){
            result.add(root);
        }
        return TreeUtil.buildTree(DeptConverter.instance.deptToDeptOptionVO(result));
    }
}

