package com.itbeast.converter;


import com.itbeast.entity.DictData;
import com.itbeast.web.admin.model.dto.DictDataDTO;
import com.itbeast.web.admin.model.vo.DictDataDetailVO;
import com.itbeast.web.admin.model.vo.DictDataVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * @author 李欣锐
 * @date 2023/5/12 10:41
 * @description: 用户模块对象转换器
 */
@Mapper
public interface DictDataConverter {
    DictDataConverter instance= Mappers.getMapper(DictDataConverter.class);

    List<DictDataVO> dictDataToDictDataVo(List<DictData> list);

    DictDataDetailVO dictDataToDictDataDetailVo(DictData dictData);

    DictData dictDataDtoToDictData(DictDataDTO dto);


}
