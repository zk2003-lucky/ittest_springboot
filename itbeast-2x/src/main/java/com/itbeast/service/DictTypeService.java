package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.DictType;
import com.itbeast.web.admin.model.dto.DictTypeDTO;
import com.itbeast.web.admin.model.dto.PageDictTypeDTO;
import com.itbeast.web.admin.model.vo.DictTypeDetailVO;
import com.itbeast.web.admin.model.vo.DictTypeVO;

import java.util.List;

/**
 * 字典类型表(DictType)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:54
 */
public interface DictTypeService extends IService<DictType> {

    PageResult<DictTypeVO> pageQuery(PageDictTypeDTO dto);

    void save(DictTypeDTO dto);

    void update(DictTypeDTO dto);

    void remove(List<String> dictCodes);

    DictTypeDetailVO detail(Long id);

    void refreshDictCache();
}

