package com.itbeast.web.admin.model.dto;


import com.itbeast.common.base.BasePage;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**

 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PagePerfMetricDTO extends BasePage {
    /**
     * 角色状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;

    /**
     * 绩效项目
     */
    private Long projectId;



    
}
