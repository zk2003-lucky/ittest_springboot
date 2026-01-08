package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.RoleMenu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 角色和菜单关联表(RoleMenu)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
public interface RoleMenuDao extends BaseMapper<RoleMenu> {
    int batchInsertRoleMenu(@Param("list") List<RoleMenu> list);
}

