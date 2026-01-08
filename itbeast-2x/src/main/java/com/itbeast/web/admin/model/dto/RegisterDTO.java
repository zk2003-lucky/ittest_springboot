package com.itbeast.web.admin.model.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import lombok.Data;


/**
 * @author: 李欣锐
 * @description:注册基类手机号、邮箱注册都继承它
 * @date: 2024/3/28
 */
@Data
public class RegisterDTO {
    @Size(min = 1,max = 20,message = "账号长度为1-20")
    @NotBlank(message = "账号不能为空")
    private String username;
    /**
     * 密码
     */

    private String password;

    /**
     * 三方社交账号表id
     */
    private Long socialUserId;
    /**
     * 三方社交账号所属渠道
     */
    private String channelType;
}
