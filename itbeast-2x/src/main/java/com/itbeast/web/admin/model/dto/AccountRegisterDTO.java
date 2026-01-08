package com.itbeast.web.admin.model.dto;

import javax.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/25
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AccountRegisterDTO extends RegisterDTO{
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


    @NotBlank(message = "姓名不能为空")
    private String realName;
}
