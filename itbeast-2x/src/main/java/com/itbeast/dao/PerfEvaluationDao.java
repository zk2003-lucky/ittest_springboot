package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.PerfEvaluation;
import com.itbeast.web.admin.model.dto.UserPerfDTO;
import org.apache.ibatis.annotations.Param;

import java.util.List;


/**
 * 考核记录表(PerfEvaluation)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
public interface PerfEvaluationDao extends BaseMapper<PerfEvaluation> {


    List<UserPerfDTO> selectUserPerformance(
            @Param("userId") Long userId,
            @Param("months") List<String> months);
    List<UserPerfDTO> selectUserYearPerformance(
            @Param("userId") Long userId,
            @Param("year") String months);
}

