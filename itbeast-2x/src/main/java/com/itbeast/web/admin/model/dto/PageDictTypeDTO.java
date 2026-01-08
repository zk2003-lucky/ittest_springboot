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
public class PageDictTypeDTO extends BasePage {
    /**
     * 字典编码
     */
    private String dictCode;

    /**
     * 字典名称
     */
    private String dictName;

    /**
     * 字典状态
     */
    private String status;
    /**
     * 起始时间
     */
    private String startTime;
    /**
     * 结束时间
     */
    private String endTime;
}
