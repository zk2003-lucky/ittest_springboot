package com.itbeast.web.admin.model.dto;

import com.itbeast.common.base.BasePage;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/15
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PageUserDTO extends BasePage {
    private String username;
    private String status;
    private Long deptId;
    /**
     * 根据deptId
     * 计算生成(当前deptId所有子集部门包含deptId)
     */
    private List<Long> deptIds;
    private String startTime;
    private String endTime;
}
