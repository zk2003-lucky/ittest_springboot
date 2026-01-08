package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.UserService;
import com.itbeast.web.admin.model.dto.AccountLoginDTO;
import com.itbeast.web.admin.model.dto.RefreshTokenDTO;
import com.itbeast.web.admin.model.vo.LoginVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/19
 */
@RestController
@RequestMapping("/admin/auth")
public class LoginController {
    @Resource
    private UserService userService;


    @PostMapping("/account/login")
    @MyLog(bizType = BizTypeEnum.LOGIN,description = "管理后台账号登录")
    public DataResult<LoginVO> accountLogin(@RequestBody @Valid AccountLoginDTO dto){
        return DataResult.success(userService.accountLogin(dto));
    }


    /**
     * 刷新token
     * @param dto
     * @return
     */
    @PostMapping("/token/refresh")
    @MyLog(bizType = BizTypeEnum.REFRESH_TOKEN,description = "管理员用户刷新token")
    public DataResult<String> refreshToken(@RequestBody @Valid RefreshTokenDTO dto){
        return DataResult.success(userService.refreshToken(dto));
    }
    /**
     * 管理后台用户登出
     * @param dto
     * @return
     */
    @PostMapping("/logout")
    @MyLog(bizType = BizTypeEnum.LOGOUT,description = "登出")
    public DataResult<Void> logout(@RequestBody @Valid RefreshTokenDTO dto){
        userService.logout(dto);
        return DataResult.success();
    }
}
