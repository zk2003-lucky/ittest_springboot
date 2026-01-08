package com.itbeast.web.admin.model.dto;

import javax.validation.constraints.NotBlank;
import lombok.Data;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/23
 */
@Data
public class PwdDTO {

    @NotBlank(message = "旧密码不能为空")
    private String oldPwd;
    @NotBlank(message = "新密码不能为空")
    private String newPwd;
}
