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
public class PageDictDataDTO extends BasePage {
    /**
     * 字典编码
     */
    private String dictCode;

    /**
     * 字典标签
     */
    private String dictLabel;

    /**
     * 字典标签状态
     */
    private String status;
}
