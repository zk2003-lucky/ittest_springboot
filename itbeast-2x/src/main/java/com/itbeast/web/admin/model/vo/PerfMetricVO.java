package com.itbeast.web.admin.model.vo;


import lombok.Data;

/**

 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Data
public class PerfMetricVO {
    /**
     * 主键 
     */
    private Long id;
    /**
     * 绩效项目ID
     */
    private Long projectId;
    /**
     * 绩效项目名称
     */
    private String projectName;
    /**
     * 指标名称
     */
    private String metricName;
    /**
     * 指标目标值
     */
    private Integer targetValue;
    /**
     * 角色状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;
    /**
     * 备注
     */
    private String remark;


    
}
