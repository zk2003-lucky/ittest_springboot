package com.itbeast.converter;

import com.itbeast.entity.Role;
import com.itbeast.web.admin.model.dto.RoleDTO;
import com.itbeast.web.admin.model.vo.RoleDetailVO;
import com.itbeast.web.admin.model.vo.RoleOptionVO;
import com.itbeast.web.admin.model.vo.RoleVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Mapper
public interface RoleConverter {

    RoleConverter instance= Mappers.getMapper(RoleConverter.class);

    List<RoleVO> roleToRoleVo(List<Role> list);

    Role roleDtoToRole(RoleDTO dto);

    RoleDetailVO roleToRoleDetailVo(Role role);

    List<RoleOptionVO> roleToRoleOptionVo(List<Role> list);


}
