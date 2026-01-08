package com.itbeast.web.admin.model.dto;

import javax.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/3/3
 */
@Data
public class PerfEvaluationDetailDTO {

    @NotNull(message = "用户ID不能为空")
    private Long userId;
    @NotNull(message = "绩效月份不能为空")
    private String perfMonth;
}
