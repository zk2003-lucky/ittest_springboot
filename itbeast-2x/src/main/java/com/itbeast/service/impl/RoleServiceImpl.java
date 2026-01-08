package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.converter.RoleConverter;
import com.itbeast.dao.MenuDao;
import com.itbeast.dao.RoleDao;
import com.itbeast.entity.Role;
import com.itbeast.service.RoleMenuService;
import com.itbeast.service.RoleService;
import com.itbeast.service.UserRoleService;
import com.itbeast.web.admin.model.dto.PageRoleDTO;
import com.itbeast.web.admin.model.dto.RoleDTO;
import com.itbeast.web.admin.model.vo.RoleDetailVO;
import com.itbeast.web.admin.model.vo.RoleOptionVO;
import com.itbeast.web.admin.model.vo.RoleVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.stream.Collectors;


/**
 * 角色表(Role)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleDao, Role> implements RoleService {
    @Resource
    private RoleMenuService roleMenuService;
    @Resource
    private MenuDao menuDao;
    @Resource
    private UserRoleService userRoleService;

    @Override
    public PageResult<RoleVO> pageQuery(PageRoleDTO dto) {
        IPage<Role> result =getBaseMapper().selectPage(new Page<>(dto.getCurrent(),dto.getSize()),new LambdaQueryWrapper<Role>()
                .like(StringUtils.hasLength(dto.getName()),Role::getName,dto.getName())
                .eq(StringUtils.hasLength(dto.getStatus()),Role::getStatus,dto.getStatus())
                .ge(StringUtils.hasLength(dto.getStartTime()),Role::getGmtCreate,dto.getStartTime())
                .le(StringUtils.hasLength(dto.getEdnTime()),Role::getGmtCreate,dto.getEdnTime())
                .eq(Role::getIsDeleted, DeletedEnum.NO.getValue())
                .orderByDesc(Role::getGmtCreate)
        );
        return PageResult.getPage(RoleConverter.instance.roleToRoleVo(result.getRecords()), result.getTotal());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void save(RoleDTO dto) {
        Role role=RoleConverter.instance.roleDtoToRole(dto);
        if(!save(role)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        //新增角色与菜单关联关系
        roleMenuService.addRoleMenu(role.getId(),dto.getMenuIds());
    }

    @Override
    public RoleDetailVO detail(Long roleId) {
        Role role = getById(roleId);
        if(role==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        RoleDetailVO result = RoleConverter.instance.roleToRoleDetailVo(role);
        result.setMenuIds(roleMenuService.getMenuIdsByRoleId(roleId));
        if(result.getMenuIds()!=null&&!result.getMenuIds().isEmpty()){
            result.setMenuIds(menuDao.getLeafIds(result.getMenuIds()));
        }
        return result;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(RoleDTO dto) {
        Role role=RoleConverter.instance.roleDtoToRole(dto);
        if(!updateById(role)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        //删除角色与菜单关联关系
        roleMenuService.deleteRoleMenuByRoleId(dto.getId());
        //新增角色与菜单关联关系
        roleMenuService.addRoleMenu(dto.getId(),dto.getMenuIds());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void remove(List<Long> ids) {
        Role role=new Role();
        role.setIsDeleted(DeletedEnum.YES.getValue());
        if(!update(role,new LambdaQueryWrapper<Role>().in(Role::getId,ids))){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        //删除角色与菜单关联表数据
        roleMenuService.deleteRoleMenuByRoleIds(ids);
        //删除用户与角色管理表数据

    }

    @Override
    public List<RoleOptionVO> options(String pattern) {
        List<Role> list=list(new LambdaQueryWrapper<Role>().select(Role::getId,Role::getName).like(StringUtils.hasLength(pattern),Role::getName,pattern).eq(Role::getIsDeleted,DeletedEnum.NO.getValue()).last("limit 100"));
        return RoleConverter.instance.roleToRoleOptionVo(list);
    }

    @Override
    public void authDefaultRole(Long userId) {
        List<Role> list = list(new LambdaQueryWrapper<Role>().select(Role::getId).eq(Role::getIsDefault, 'Y').eq(Role::getIsDeleted, DeletedEnum.NO.getValue()));
        List<Long> ids=list.stream().map(item-> item.getId()).collect(Collectors.toList());
        if(!ids.isEmpty()){
            userRoleService.batchInsertUserRole(userId,ids);
        }

    }
}

