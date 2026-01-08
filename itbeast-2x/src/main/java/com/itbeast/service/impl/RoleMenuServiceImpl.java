package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.exception.BizException;
import com.itbeast.dao.RoleMenuDao;
import com.itbeast.entity.RoleMenu;
import com.itbeast.service.RoleMenuService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 角色和菜单关联表(RoleMenu)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Service
public class RoleMenuServiceImpl extends ServiceImpl<RoleMenuDao, RoleMenu> implements RoleMenuService {

    @Override
    public List<Long> getMenuIdsByRoleId(Long roleId) {
        return list(new LambdaQueryWrapper<RoleMenu>().eq(RoleMenu::getRoleId,roleId)).stream().map(RoleMenu::getMenuId).collect(Collectors.toList());
    }

    @Override
    public void addRoleMenu(Long roleId, List<Long> menuIds) {
        if(roleId==null||menuIds==null||menuIds.isEmpty()){
            return;
        }
        List<RoleMenu> inserts=menuIds.stream().map(menuId->{
            RoleMenu roleMenu=new RoleMenu();
            roleMenu.setMenuId(menuId);
            roleMenu.setRoleId(roleId);
            return roleMenu;
        }).collect(Collectors.toList());
        if(!SqlHelper.retBool(getBaseMapper().batchInsertRoleMenu(inserts))){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public void deleteRoleMenuByRoleId(Long roleId) {
        remove(new LambdaQueryWrapper<RoleMenu>().eq(RoleMenu::getRoleId,roleId));
    }

    @Override
    public void deleteRoleMenuByRoleIds(List<Long> ids) {
        if(ids==null||ids.isEmpty()){
            return;
        }
        remove(new LambdaQueryWrapper<RoleMenu>().in(RoleMenu::getRoleId,ids));
    }
}

