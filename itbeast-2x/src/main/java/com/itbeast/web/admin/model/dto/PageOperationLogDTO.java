package com.itbeast.web.admin.model.dto;

import com.itbeast.common.base.BasePage;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PageOperationLogDTO extends BasePage {

    private String ip;

    private String operationName;

    private String status;


    private String operationType;

    private String startTime;

    private String endTime;

    private List<Long> ids;

}
