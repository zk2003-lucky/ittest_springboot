package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.DictType;
import com.itbeast.web.admin.model.vo.DictOptionVO;

import java.util.List;

/**
 * 字典类型表(DictType)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:54
 */
public interface DictTypeDao extends BaseMapper<DictType> {
    List<DictOptionVO> getDictTypeAll();
}

