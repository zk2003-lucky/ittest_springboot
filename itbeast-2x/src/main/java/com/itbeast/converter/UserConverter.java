package com.itbeast.converter;

import com.itbeast.entity.User;
import com.itbeast.web.admin.model.dto.AccountRegisterDTO;
import com.itbeast.web.admin.model.dto.ProfileDTO;
import com.itbeast.web.admin.model.dto.RegisterDTO;
import com.itbeast.web.admin.model.dto.UserDTO;
import com.itbeast.web.admin.model.vo.LoginVO;
import com.itbeast.web.admin.model.vo.ProfileVO;
import com.itbeast.web.admin.model.vo.UserDetailVO;
import org.mapstruct.Mapper;
import org.mapstruct.SubclassMapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface UserConverter {
    UserConverter instance= Mappers.getMapper(UserConverter.class);

    LoginVO userToLoginVo(User user);

    @SubclassMapping(source = AccountRegisterDTO.class,target = User.class)
    User registerConverter(RegisterDTO dto);

    User userDtoToUser(UserDTO dto);

    UserDetailVO userToUserDetailVo(User vo);

    ProfileVO userToProfileVo(User user);

    User profileDtoToUser(ProfileDTO dto);
}
