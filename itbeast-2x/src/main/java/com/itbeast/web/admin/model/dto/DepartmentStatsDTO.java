package com.itbeast.web.admin.model.dto;

import lombok.Data;

@Data
public class DepartmentStatsDTO {
    private Long deptId;
    private String deptName;
    private Integer excellent;  // 优秀人数
    private Integer good;       // 良好人数
    private Integer average;    // 一般人数
    private Integer poor;       // 差人数
}