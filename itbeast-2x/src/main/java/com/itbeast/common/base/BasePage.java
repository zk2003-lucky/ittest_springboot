package com.itbeast.common.base;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotNull;
import lombok.Data;



/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/1
 */
@Data
public class BasePage {
    /**
     * 分页大小
     */
    @NotNull(message = "分页大小值不能为空")
    @Max(value = 1000,message = "最大只能查询1000条数据")
    private Integer size;

    /**
     * 当前页页码
     */
    @NotNull(message = "当前页页码不能为空")
    private Integer current;
}
