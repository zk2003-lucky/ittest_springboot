package com.itbeast.web.admin.model.dto;

import com.itbeast.common.base.BasePage;
import lombok.Data;
import lombok.EqualsAndHashCode;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2023/11/11
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PagePostDTO extends BasePage {
    /**
     * 岗位编码
     */
    private String postCode;
    /**
     * 岗位名称
     */
    private String postName;

    /**
     * 状态
     */
    private String status;
}
