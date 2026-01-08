package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.exception.BizException;
import com.itbeast.dao.UserRoleDao;
import com.itbeast.entity.UserRole;
import com.itbeast.service.UserRoleService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户和角色关联表(UserRole)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:58
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleDao, UserRole> implements UserRoleService {

    @Override
    public List<Long> getRoleIdsByUserId(Long userId) {
        return list(new LambdaQueryWrapper<UserRole>().select(UserRole::getRoleId).eq(UserRole::getUserId,userId)).stream().map(UserRole::getRoleId).collect(Collectors.toList());
    }

    @Override
    public void batchInsertUserRole(Long userId, List<Long> roleIds) {
        if(userId==null||roleIds==null||roleIds.isEmpty()){
            return;
        }
        List<UserRole> list=roleIds.stream().map(roleId->{
            UserRole userRole=new UserRole();
            userRole.setRoleId(roleId);
            userRole.setUserId(userId);
            return userRole;
        }).collect(Collectors.toList());
        if(!SqlHelper.retBool(getBaseMapper().batchInsertUserRole(list))){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public void removeUserRoleByUserId(Long userId) {
        if(userId==null){
            return;
        }
        remove(new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId,userId));
    }

    @Override
    public String getRoleNameByUserId(Long userId) {
        return getBaseMapper().getRoleNameByUserId(userId);
    }
}

