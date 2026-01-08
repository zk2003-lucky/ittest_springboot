package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.UserRole;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户和角色关联表(UserRole)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:58
 */
public interface UserRoleDao extends BaseMapper<UserRole> {
    int batchInsertUserRole(@Param("list") List<UserRole> list);

    String getRoleNameByUserId(@Param("userId") Long userId);
}

