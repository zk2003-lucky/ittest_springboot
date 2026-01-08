package com.itbeast.converter;


import com.itbeast.entity.PerfMetric;
import com.itbeast.web.admin.model.dto.PerfMetricDTO;
import com.itbeast.web.admin.model.vo.PerfMetricDetailVO;
import com.itbeast.web.admin.model.vo.PerfMetricVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * @author 李欣锐
 * @date 2023/5/12 10:41
 * @description: 用户模块对象转换器
 */
@Mapper
public interface PerfMetricConverter {
    PerfMetricConverter instance= Mappers.getMapper(PerfMetricConverter.class);

    List<PerfMetricVO> perfMetricToPerfMetricVo(List<PerfMetric> list);

    PerfMetric perfMetricDtoToPerfMetric(PerfMetricDTO dto);

    PerfMetricDetailVO perfMetricToPerfMetricDetailVo(PerfMetric perfMetric);


}
