package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.entity.User;
import com.itbeast.service.CommonService;
import com.itbeast.service.RegisterService;
import com.itbeast.service.UserService;
import com.itbeast.web.admin.model.dto.AccountRegisterDTO;
import com.itbeast.web.admin.model.vo.LoginVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/25
 */
@Service
public class RegisterServiceImpl implements RegisterService {

    @Resource
    private CommonService commonService;

    @Resource
    private UserService userService;


    @Override
    public LoginVO accountRegister(AccountRegisterDTO dto) {
        //账号登录前添加图文验证码校验
        commonService.verifyCaptchaCode(dto.getCaptchaToken(), dto.getCaptcha());
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.select(User::getId).last("limit 1").eq(User::getUsername, dto.getUsername()).eq(User::getIsDeleted, DeletedEnum.NO.getValue());
        User user = userService.getOne(queryWrapper);
        if (user != null) {
            throw new BizException(ResponseCode.ACCOUNT_EXISTS_REGISTER_ERROR);
        }
        return userService.extractedRegister(dto);
    }

}
