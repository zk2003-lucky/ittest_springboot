package com.itbeast.web.admin.model.dto;

import javax.validation.constraints.NotBlank;
import lombok.Data;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/22
 */
@Data
public class RefreshTokenDTO {

    @NotBlank(message = "刷新token不能为空")
    private String refreshToken;
}
