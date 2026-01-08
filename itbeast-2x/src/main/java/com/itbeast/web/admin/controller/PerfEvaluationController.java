package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.PerfEvaluationService;
import com.itbeast.web.admin.model.dto.PagePerfEvaluationDTO;
import com.itbeast.web.admin.model.dto.PerfEvaluationDTO;
import com.itbeast.web.admin.model.dto.PerfEvaluationDetailDTO;
import com.itbeast.web.admin.model.vo.PerfEvaluationDetailVO;
import com.itbeast.web.admin.model.vo.PerfEvaluationVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/19
 */
@RestController
@RequestMapping("/admin/perf/evaluation")
public class PerfEvaluationController {
    @Resource
    private PerfEvaluationService perfEvaluationService;

    @ApiSecurity
    @PostMapping("/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询绩效评估列表")
    public DataResult<PageResult<PerfEvaluationVO>> pageQuery(@RequestBody @Validated PagePerfEvaluationDTO dto){
        return DataResult.success(perfEvaluationService.pageQuery(dto));
    }


    @DeleteMapping("/remove")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除绩效评估记录")
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        perfEvaluationService.remove(ids);
        return DataResult.success();
    }

    @GetMapping("/{id}/get")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询绩效评估详情")
    public DataResult<PerfEvaluationDetailVO> detail(@PathVariable("id") Long id){
        return DataResult.success(perfEvaluationService.detail(id));
    }
    @PostMapping("/get")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询绩效评估详情")
    public DataResult<PerfEvaluationDetailVO> detail(@RequestBody PerfEvaluationDetailDTO dto){
        return DataResult.success(perfEvaluationService.detail(dto));
    }
    @PostMapping("/createOrUpdate")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.INSERT,description = "绩效评估")
    public DataResult<Void> createOrUpdate(@RequestBody @Valid PerfEvaluationDTO dto){
        perfEvaluationService.createOrUpdate(dto);
        return DataResult.success();
    }


}
