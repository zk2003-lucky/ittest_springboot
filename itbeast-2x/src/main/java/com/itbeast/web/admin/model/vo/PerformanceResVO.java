package com.itbeast.web.admin.model.vo;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PerformanceResVO {
    private String userName;
    private String year;
    private List<PerformanceDataVO> performanceData;
}