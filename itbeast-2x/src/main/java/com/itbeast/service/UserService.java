package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.User;
import com.itbeast.web.admin.model.dto.*;
import com.itbeast.web.admin.model.vo.LoginVO;
import com.itbeast.web.admin.model.vo.ProfileVO;
import com.itbeast.web.admin.model.vo.UserDetailVO;
import com.itbeast.web.admin.model.vo.UserVO;

import java.util.List;

/**
 * 系统用户信息表(User)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:57
 */
public interface UserService extends IService<User> {

    LoginVO accountLogin(AccountLoginDTO dto);

    String refreshToken(RefreshTokenDTO dto);

    void logout(RefreshTokenDTO dto);

    LoginVO extractedLoginResult(User user);

    LoginVO extractedRegister(RegisterDTO dto);

    PageResult<UserVO> pageQuery(PageUserDTO dto);

    void save(UserDTO dto);

    UserDetailVO detail(Long userId);

    void update(UserDTO dto);

    void remove(List<Long> ids);

    void resetPwd(Long userId);

    ProfileVO getProfile(Long userId);

    String getUserName(Long id);
    String getRealName(Long id);
}

