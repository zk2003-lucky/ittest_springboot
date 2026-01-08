package com.itbeast.web.admin.model.vo;

import com.itbeast.web.admin.model.dto.DepartmentStatsDTO;
import lombok.Data;

import java.util.List;

@Data
public class DepartmentTreeVO {
    private Long deptId;
    private String deptName;
    private List<DepartmentTreeVO> children;  // 子部门
    private DepartmentStatsDTO stats;        // 绩效数据
}