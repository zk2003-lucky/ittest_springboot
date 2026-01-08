package com.itbeast.web.admin.model.dto;

import com.itbeast.config.validator.group.Update;
import javax.validation.constraints.NotNull;
import lombok.Data;



/**
 * 岗位信息表(Post)表实体类
 *
 * @author 李欣锐
 * @since 2024-04-10 22:29:40
 */
@Data
public class PostDTO {



    /**
     * 岗位ID
     */
    @NotNull(groups = {Update.class},message = "id不能为空")
    private Long id;
    /**
     * 岗位编码
     */
    private String postCode;
    /**
     * 岗位名称
     */
    private String postName;
    /**
     * 显示顺序
     */
    private Integer postSort;
    /**
     * 部门状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;


}
