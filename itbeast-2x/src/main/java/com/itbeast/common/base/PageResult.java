package com.itbeast.common.base;

import lombok.Data;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/1
 */
@Data
public class PageResult<T> {
    private long total;

    private List<T> list;

    private PageResult(List<T> list,long total){
        this.total=total;
        this.list=list;
    }

    /**
     * 分页响应方法
     * @param list
     * @param total
     * @return
     * @param <T>
     */
    public static <T> PageResult<T> getPage(List<T> list,long total){
        return new PageResult<>(list,total);
    }
}
