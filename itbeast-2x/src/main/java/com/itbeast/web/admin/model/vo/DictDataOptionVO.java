package com.itbeast.web.admin.model.vo;


import lombok.Data;

/**
 * 字典类型表(SysDictType)表实体类
 *
 * @author 李欣锐
 * @since 2023-11-10 22:47:34
 */
@Data
public class DictDataOptionVO {
    /**
     * 字典数据id
     */
    private Long id;
    /**
     * 字典类型编码
     */
    private String dictCode;
    /**
     * 字典项名称
     */
    private String dictLabel;
    /**
     * 字典项值
     */
    private String dictValue;






}
