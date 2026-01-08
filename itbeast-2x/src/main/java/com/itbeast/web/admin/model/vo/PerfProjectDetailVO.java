package com.itbeast.web.admin.model.vo;

import com.itbeast.config.validator.group.Update;
import javax.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/3/3
 */
@Data
public class PerfProjectDetailVO {

    /**
     * 主键
     */

    @NotNull(groups = {
            Update.class
    },message = "id不能为空")
    private Long id;
    /**
     * 绩效项目名称
     */
    private String name;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 岗位ID
     */
    private Long postId;
    /**
     * 备注
     */
    private String remark;
}
