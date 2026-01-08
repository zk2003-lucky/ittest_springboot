package com.itbeast.web.admin.model.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/3/3
 */
@Data
public class PerfProjectVO {

    /**
     * 主键
     */
    private Long id;
    /**
     * 绩效项目名称
     */
    private String name;
    /**
     * 部门名称
     */
    private String deptName;
    /**
     * 岗位名称
     */
    private String postName;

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

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;
}
