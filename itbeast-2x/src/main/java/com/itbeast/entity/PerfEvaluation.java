package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 考核记录表(PerfEvaluation)表实体类
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@Data
@TableName("perf_evaluation")
public class PerfEvaluation  {

    /**
     * 主键 
     */
    private Long id;
    /**
     * 部门ID
     */
    private Long deptId;
    /**
     * 部门
     */
    private String deptName;
    /**
     * 岗位ID
     */
    private String postId;
    /**
     * 岗位
     */
    private String postName;
    /**
     * 员工ID
     */
    private String userId;
    /**
     * 员工工号
     */
    private String username;
    /**
     * 姓名
     */
    private String realName;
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
     * 逻辑删除标识(N-未删除；Y-已删除)
     */
    private String isDeleted;
    /**
     * 创建者
     */
    private Long creator;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新者
     */
    private Long updater;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

    
}
