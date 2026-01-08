package com.itbeast.web.admin.model.vo;


import lombok.Data;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2023/11/13
 */

@Data
public class PerfEvaluationDetailVO  {
    private Long id;

    /**
     * 员工工号
     */
    private String username;

    /**
     * 员工姓名
     */
    private String realName;
    /**
     * 员工ID
     */
    private Long userId;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 岗位ID
     */
    private Long postId;

    /**
     * 绩效月份
     */
    private String perfMonth;
    /**
     * 总得分
     */
    private Integer score;

    /**
     * 绩效等级(EXCELLENT:优秀，GOOD:良好，AVERAGE:一般，POOR:差)
     */
    private String grade;
    /**
     * 备注
     */
    private String remark;

    /**
     * 绩效指标考核记录
     */
    List<PerfMetricEvaluationVO> evaluationVOList;

}
