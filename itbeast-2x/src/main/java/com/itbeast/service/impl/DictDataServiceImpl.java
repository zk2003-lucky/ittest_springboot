package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.converter.DictDataConverter;
import com.itbeast.dao.DictDataDao;
import com.itbeast.entity.DictData;
import com.itbeast.service.DictDataService;
import com.itbeast.web.admin.model.dto.DictDataDTO;
import com.itbeast.web.admin.model.dto.PageDictDataDTO;
import com.itbeast.web.admin.model.vo.DictDataDetailVO;
import com.itbeast.web.admin.model.vo.DictDataVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 字典数据表(DictData)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:54
 */
@Service
public class DictDataServiceImpl extends ServiceImpl<DictDataDao, DictData> implements DictDataService {

    @Override
    public PageResult<DictDataVO> pageQuery(PageDictDataDTO dto) {
        IPage<DictData> result = getBaseMapper().selectPage(new Page<>(dto.getCurrent(), dto.getSize()),
                new LambdaQueryWrapper<DictData>()
                        .select(DictData::getId, DictData::getDictLabel, DictData::getDictCode,DictData::getDictValue, DictData::getStatus, DictData::getRemark, DictData::getGmtCreate, DictData::getGmtModified)
                        .like(StringUtils.hasLength(dto.getDictCode()), DictData::getDictCode, dto.getDictCode())
                        .like(StringUtils.hasLength(dto.getDictLabel()), DictData::getDictLabel, dto.getDictLabel())
                        .eq(dto.getStatus()!=null, DictData::getStatus, dto.getStatus())
                        .eq(DictData::getIsDeleted, DeletedEnum.NO.getValue()));

        return PageResult.getPage(DictDataConverter.instance.dictDataToDictDataVo(result.getRecords()), result.getTotal());
    }

    @Override
    public List<DictDataVO> dictDataList(String dictCode) {
        List<DictData> list = lambdaQuery().eq(DictData::getDictCode, dictCode).eq(DictData::getIsDeleted, DeletedEnum.NO.getValue()).list();
        return DictDataConverter.instance.dictDataToDictDataVo(list);
    }

    @Override
    public DictDataDetailVO detail(Long id) {
        DictData dictData = getById(id);
        return DictDataConverter.instance.dictDataToDictDataDetailVo(dictData);
    }

    @Override
    public void update(DictDataDTO dto) {
        DictData dictData = DictDataConverter.instance.dictDataDtoToDictData(dto);
        if (!updateById(dictData)) {
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public void save(DictDataDTO dto) {
        DictData dictData = DictDataConverter.instance.dictDataDtoToDictData(dto);
        if (!save(dictData)) {
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }

    @Override
    public void remove(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        if (!remove(new LambdaQueryWrapper<DictData>().in(DictData::getId, ids))) {
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
    }
}

