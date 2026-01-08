package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.PerfMetricService;
import com.itbeast.web.admin.model.dto.PagePerfMetricDTO;
import com.itbeast.web.admin.model.dto.PerfMetricDTO;
import com.itbeast.web.admin.model.vo.DictDataVO;
import com.itbeast.web.admin.model.vo.PerfMetricDetailVO;
import com.itbeast.web.admin.model.vo.PerfMetricVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/27
 */
@RestController
@RequestMapping("/admin/perf/metric")
public class PerfMetricController {
    @Resource
    private PerfMetricService perfMetricService;
    @PostMapping("/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询绩效指标")
    @ApiSecurity
    public DataResult<PageResult<PerfMetricVO>> pageQuery(@RequestBody @Validated PagePerfMetricDTO dto){
        return DataResult.success(perfMetricService.pageQuery(dto));
    }
    @GetMapping("/{projectId}/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询询绩效指标列表")
    @ApiSecurity
    public DataResult<List<PerfMetricVO>> perfMetricList(@PathVariable("projectId") Long projectId){
        return DataResult.success(perfMetricService.perfMetricList(projectId));
    }
    @GetMapping("/{id}/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询询绩效指标详情")
    @ApiSecurity
    public DataResult<PerfMetricDetailVO> detail(@PathVariable("id") Long id){
        return DataResult.success(perfMetricService.detail(id));
    }
    @PutMapping("/update")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "修改询绩效指标")
    @ApiSecurity
    public DataResult<Void> update(@RequestBody @Validated({Update.class}) PerfMetricDTO dto){
        perfMetricService.update(dto);
        return DataResult.success();
    }

    @PostMapping("/create")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "新增询绩效指标")
    @ApiSecurity
    public DataResult<List<DictDataVO>> save(@RequestBody @Valid PerfMetricDTO dto){
        perfMetricService.save(dto);
        return DataResult.success();
    }
    @DeleteMapping("/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "批量删除询绩效指标")
    @ApiSecurity
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        perfMetricService.remove(ids);
        return DataResult.success();
    }


}
