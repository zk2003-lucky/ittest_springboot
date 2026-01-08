package com.itbeast.common.base;

import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/20
 */
@Data
public class TreeNode <T> implements Serializable {

    /**
     * id
     */
    private Long id;

    /**
     * 上级id
     */
    private Long parentId;


    /**
     * 子集数据
     */
    private List<T> children=new ArrayList<>();
}
