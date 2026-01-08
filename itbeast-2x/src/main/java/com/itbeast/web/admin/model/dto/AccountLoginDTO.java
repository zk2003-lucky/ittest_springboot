package com.itbeast.web.admin.model.dto;

import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/2
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AccountLoginDTO extends LoginDTO{


    /**
     * 密码
     */
    private String password;

    /**
     * 验证码captchaToken
     */
    @NotBlank(message = "captchaToken不能为空")
    private String captchaToken;
    /**
     * 验证码
     */
    @NotBlank(message = "验证码不能为空")
    private String captcha;



}
