package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.entity.UserRole;

import java.util.List;

/**
 * 用户和角色关联表(UserRole)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:58
 */
public interface UserRoleService extends IService<UserRole> {

    List<Long> getRoleIdsByUserId(Long userId);

    void batchInsertUserRole(Long userId,List<Long> roleIds);

    void removeUserRoleByUserId(Long userId);
    String getRoleNameByUserId(Long userId);

}

