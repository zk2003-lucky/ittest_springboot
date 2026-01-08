package com.itbeast.web.admin.model.dto;

import lombok.Data;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/23
 */
@Data
public class ProfileDTO {

    private String username;
    private String nickName;
    private String realName;
    private String gender;
    private String phone;
    private String email;
    private String avatar;
    private Long deptId;
}
