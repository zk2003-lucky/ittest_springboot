package com.itbeast.web.admin.model.dto;

import javax.validation.constraints.NotBlank;
import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/19
 */
@Data
public class LoginDTO {
    /**
     * 账号
     */
    @NotBlank(message = "账号不能为空")
    private String account;

    /**
     * 三方社交账号表id
     */
    private Long socialUserId;
    /**
     * 三方社交账号所属渠道
     */
    private String channelType;
}
