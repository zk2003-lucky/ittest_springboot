package com.itbeast.web.admin.model.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 考核记录表(PerfEvaluation)表实体类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Data
public class PerfEvaluationVO {

    /**
     * 主键 
     */
    private Long id;
    /**
     * 部门
     */
    private String deptName;
    /**
     * 岗位
     */
    private String postName;
    /**
     * 员工工号
     */
    private String username;
    /**
     * 真实姓名
     */
    private String realName;

    /**
     * 绩效月份
     */
    @JsonFormat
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
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

    
}
