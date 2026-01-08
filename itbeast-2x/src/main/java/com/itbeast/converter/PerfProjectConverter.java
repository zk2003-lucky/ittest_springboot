package com.itbeast.converter;


import com.itbeast.entity.PerfProject;
import com.itbeast.web.admin.model.dto.PerfProjectDTO;
import com.itbeast.web.admin.model.vo.PerfProjectDetailVO;
import com.itbeast.web.admin.model.vo.PerfProjectVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * @author 李欣锐
 * @date 2023/5/12 10:41
 * @description: 用户模块对象转换器
 */
@Mapper
public interface PerfProjectConverter {
    PerfProjectConverter instance= Mappers.getMapper(PerfProjectConverter.class);

    List<PerfProjectVO> perfProjectToPerfProjectVo(List<PerfProject> list);

    PerfProject perfProjectToPerfProject(PerfProjectDTO dto);

    PerfProjectDetailVO perfProjectToPerfProjectDetailVo(PerfProject perfProject);


}
