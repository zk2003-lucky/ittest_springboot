package com.itbeast.web.admin.model.dto;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2023/11/13
 */

@Data
public class PerfEvaluationDTO {
    private Long id;

    /**
     * 员工工号
     */

    private String username;
    /**
     * 员工工号
     */

    private String realName;
    /**
     * 员工ID
     */
    @NotNull(message = "员工ID不能为空")
    private Long userId;
    /**
     * 部门ID
     */
    @NotNull(message = "部门ID不能为空")
    private Long deptId;
    /**
     * 岗位ID
     */
    @NotNull(message = "岗位ID不能为空")
    private Long postId;

    /**
     * 绩效月份
     */
    @NotBlank(message = "绩效不能为空")
    private String perfMonth;
    /**
     * 总得分
     */
    @NotNull(message = "总分不能为空")
    private Integer score;

    /**
     * 绩效等级(EXCELLENT:优秀，GOOD:良好，AVERAGE:一般，POOR:差)
     */
    @NotBlank(message = "绩效等级不能为空")
    private String grade;
    /**
     * 备注
     */
    private String remark;


    /**
     * 绩效指标考核记录
     */
    List<PerfMetricEvaluationDTO> metricList;

}
