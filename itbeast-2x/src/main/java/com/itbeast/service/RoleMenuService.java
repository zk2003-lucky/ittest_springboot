package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.entity.RoleMenu;

import java.util.List;

/**
 * 角色和菜单关联表(RoleMenu)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
public interface RoleMenuService extends IService<RoleMenu> {


    List<Long> getMenuIdsByRoleId(Long roleId);

    void addRoleMenu(Long roleId,List<Long> menuIds);
    void deleteRoleMenuByRoleId(Long roleId);

    void deleteRoleMenuByRoleIds(List<Long> ids);
}

