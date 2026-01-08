package com.itbeast.web.admin.model.dto;

import lombok.Data;

@Data
public class UserPerfDTO {
    private String perfMonth;  // 格式: YYYY-MM
    private String userName;
    private String grade;     // EXCELLENT/GOOD/...
}