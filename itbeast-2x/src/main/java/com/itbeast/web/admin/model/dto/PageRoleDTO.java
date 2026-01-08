package com.itbeast.web.admin.model.dto;

import com.itbeast.common.base.BasePage;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PageRoleDTO extends BasePage {

    private String name;

    private String status;

    private String startTime;

    private String ednTime;
}
