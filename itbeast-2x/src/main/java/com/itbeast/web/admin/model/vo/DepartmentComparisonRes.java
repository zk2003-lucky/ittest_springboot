package com.itbeast.web.admin.model.vo;

import com.itbeast.web.admin.model.dto.DepartmentStatsDTO;
import lombok.Builder;
import lombok.Data;

import java.util.List;

// 最终响应结构
@Data
@Builder
public class DepartmentComparisonRes {
    private Integer year;
    private List<DepartmentStatsDTO> stats;
}