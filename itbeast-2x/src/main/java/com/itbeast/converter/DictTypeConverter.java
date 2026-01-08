package com.itbeast.converter;


import com.itbeast.entity.DictType;
import com.itbeast.web.admin.model.dto.DictTypeDTO;
import com.itbeast.web.admin.model.vo.DictTypeDetailVO;
import com.itbeast.web.admin.model.vo.DictTypeVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * @author 李欣锐
 * @date 2023/5/12 10:41
 * @description: 用户模块对象转换器
 */
@Mapper
public interface DictTypeConverter {
    DictTypeConverter instance= Mappers.getMapper(DictTypeConverter.class);

    List<DictTypeVO> dictTypeToDictTypeVo(List<DictType> list);

    DictType dictTypeDtoToDictType(DictTypeDTO dto);

    DictTypeDetailVO dictTypeToDictTypeDetailVo(DictType dictType);


}
