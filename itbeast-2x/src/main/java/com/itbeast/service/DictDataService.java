package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.DictData;
import com.itbeast.web.admin.model.dto.DictDataDTO;
import com.itbeast.web.admin.model.dto.PageDictDataDTO;
import com.itbeast.web.admin.model.vo.DictDataDetailVO;
import com.itbeast.web.admin.model.vo.DictDataVO;

import java.util.List;

/**
 * 字典数据表(DictData)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:54
 */
public interface DictDataService extends IService<DictData> {

    PageResult<DictDataVO> pageQuery(PageDictDataDTO dto);

    List<DictDataVO> dictDataList(String dictCode);

    DictDataDetailVO detail(Long id);

    void update(DictDataDTO dto);

    void save(DictDataDTO dto);

    void remove(List<Long> ids);
}

