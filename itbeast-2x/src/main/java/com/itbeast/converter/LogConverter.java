package com.itbeast.converter;

import com.itbeast.entity.OperationLog;
import com.itbeast.web.admin.model.vo.OperationLogVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/2/4
 */
@Mapper
public interface LogConverter {
    LogConverter instance= Mappers.getMapper(LogConverter.class);

    List<OperationLogVO> operationLogToOperationLogVO(List<OperationLog> list);
}
