package com.itbeast.web.admin.model.dto;


import com.itbeast.common.base.BasePage;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2023/11/13
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PagePerfEvaluationDTO extends BasePage {


    /**
     * 员工工号
     */
    private String username;
    /**
     * 员工ID
     */
    private String userId;
    /**
     * 绩效月份
     */
    private String perfMonth;

}
