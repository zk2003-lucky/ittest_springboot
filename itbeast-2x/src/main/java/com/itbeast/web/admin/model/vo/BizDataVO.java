package com.itbeast.web.admin.model.vo;

import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/21
 */
@Data
public class BizDataVO {
    /**
     * 订单数量
     */
    private Long orderCount;
    /**
     * 保险类型
     */
    private Long insuranceCount;
    /**
     * 快递数量
     */
    private Long expressCount;

}
