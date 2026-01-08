package com.itbeast.web.admin.model.dto;

import com.itbeast.config.validator.group.Update;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * @author:     李欣锐
 * @description:  
 * @date:    2024/10/16
 */
@Data
public class UserDTO {
    @NotNull(groups = {
            Update.class
    },message = "用户id不能为空")
    private Long id;
    @NotBlank(message = "账号不能为空")
    private String username;
    @NotBlank(message = "姓名不能为空")
    private String realName;
    @NotNull(message = "状态不能为空")
    private String status;
    private String gender;
    private String avatar;
    private String phone;
    private String email;
    private Long deptId;
    private Long postId;
    private List<Long> roleIds;


}
