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
public class PagePerfProjectDTO extends BasePage {


    /**
     * 字典名称
     */
    private String name;


}
