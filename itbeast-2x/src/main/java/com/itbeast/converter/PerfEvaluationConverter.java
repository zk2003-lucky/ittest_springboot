package com.itbeast.converter;


import com.itbeast.entity.PerfEvaluation;
import com.itbeast.entity.User;
import com.itbeast.web.admin.model.dto.PerfEvaluationDTO;
import com.itbeast.web.admin.model.vo.PerfEvaluationDetailVO;
import com.itbeast.web.admin.model.vo.PerfEvaluationVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * @author 李欣锐
 * @date 2023/5/12 10:41
 * @description: 用户模块对象转换器
 */
@Mapper
public interface PerfEvaluationConverter {
    PerfEvaluationConverter instance= Mappers.getMapper(PerfEvaluationConverter.class);

    List<PerfEvaluationVO> perfEvaluationToPerfEvaluationVo(List<PerfEvaluation> list);

    PerfEvaluationDetailVO perfEvaluationToPerfEvaluationDetailVO(PerfEvaluation perfEvaluation);
    PerfEvaluationDetailVO userToPerfEvaluationDetailVO(User user);
    PerfEvaluation perfEvaluationDTOToPerfEvaluation(PerfEvaluationDTO dto);

}
