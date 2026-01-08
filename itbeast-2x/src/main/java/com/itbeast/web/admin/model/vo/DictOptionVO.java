package com.itbeast.web.admin.model.vo;


import lombok.Data;

import java.util.List;

/**
 * 字典类型表(SysDictType)表实体类
 *
 * @author 李欣锐
 * @since 2023-11-10 22:47:34
 */
@Data
public class DictOptionVO {


    /**
     * 字典名称
     */
    private String dictName;
    /**
     * 字典类型编码
     */
    private String dictCode;

    /**
     * 字典类型值列表
     */
    private List<DictDataOptionVO> list;



}
