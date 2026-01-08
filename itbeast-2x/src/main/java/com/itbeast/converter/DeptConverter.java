package com.itbeast.converter;

import com.itbeast.entity.Dept;
import com.itbeast.web.admin.model.dto.DeptDTO;
import com.itbeast.web.admin.model.vo.DeptDetailVO;
import com.itbeast.web.admin.model.vo.DeptOptionVO;
import com.itbeast.web.admin.model.vo.DeptVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Mapper
public interface DeptConverter {

    DeptConverter instance= Mappers.getMapper(DeptConverter.class);

    List<DeptVO> deptToDeptVo(List<Dept> list);
    List<DeptOptionVO> deptToDeptOptionVO(List<Dept> list);

    Dept deptDtoToDept(DeptDTO dto);
    DeptDetailVO deptToDeptDetailVO(Dept dept);



}
