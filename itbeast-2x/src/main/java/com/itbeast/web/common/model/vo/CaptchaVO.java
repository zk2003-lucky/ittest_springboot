package com.itbeast.web.common.model.vo;

import lombok.Data;

/**
 * @author 李欣锐
 * @date 2024/3/27
 * @description: 图文验证码实体类
 */
@Data
public class CaptchaVO {
    /**
     * 验证码captchaToken
     */
    private String captchaToken;
    /**
     * 验证码图片
     */
    private String captchaImageBase64;
}
