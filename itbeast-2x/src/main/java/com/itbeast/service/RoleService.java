package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.Role;
import com.itbeast.web.admin.model.dto.PageRoleDTO;
import com.itbeast.web.admin.model.dto.RoleDTO;
import com.itbeast.web.admin.model.vo.RoleDetailVO;
import com.itbeast.web.admin.model.vo.RoleOptionVO;
import com.itbeast.web.admin.model.vo.RoleVO;

import java.util.List;

/**
 * 角色表(Role)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
public interface RoleService extends IService<Role> {

    PageResult<RoleVO> pageQuery(PageRoleDTO dto);

    void save(RoleDTO dto);

    RoleDetailVO detail(Long roleId);

    void update(RoleDTO dto);

    void remove(List<Long> ids);

    List<RoleOptionVO> options(String pattern);

    void authDefaultRole(Long userId);
}

