package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.RegisterService;
import com.itbeast.web.admin.model.dto.AccountRegisterDTO;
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
 * @date: 2024/11/25
 */
@RestController
@RequestMapping("/admin/auth")
public class RegisterController {
    @Resource
    private RegisterService registerService;

    @PostMapping("/account/register")
    @MyLog(bizType = BizTypeEnum.REGISTER,description = "账号注册并登录")
    public DataResult<LoginVO> accountLogin(@RequestBody @Valid AccountRegisterDTO dto){
        return DataResult.success(registerService.accountRegister(dto));
    }
}
