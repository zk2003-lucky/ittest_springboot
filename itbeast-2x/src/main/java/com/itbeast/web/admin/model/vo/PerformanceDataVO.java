package com.itbeast.web.admin.model.vo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PerformanceDataVO {
    private Integer month;
    private String monthLabel;
    private Integer level;
    private String levelLabel;
}