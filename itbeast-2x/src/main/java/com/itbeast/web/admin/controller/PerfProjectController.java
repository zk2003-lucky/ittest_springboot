package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.PerfProjectService;
import com.itbeast.web.admin.model.dto.PagePerfProjectDTO;
import com.itbeast.web.admin.model.dto.PerfProjectDTO;
import com.itbeast.web.admin.model.vo.PerfProjectDetailVO;
import com.itbeast.web.admin.model.vo.PerfProjectVO;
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
@RequestMapping("/admin/perf/project")
public class PerfProjectController {
    @Resource
    private PerfProjectService perfProjectService;

    @ApiSecurity
    @PostMapping("/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询绩效项目")
    public DataResult<PageResult<PerfProjectVO>> pageQuery(@RequestBody @Validated PagePerfProjectDTO dto){
        return DataResult.success(perfProjectService.pageQuery(dto));
    }


    @PostMapping("/create")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新增绩效项目")
    public DataResult<Void> save(@RequestBody @Valid PerfProjectDTO dto){
        perfProjectService.save(dto);
        return DataResult.success();
    }
    @PutMapping("/update")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "更新绩效项目")
    public DataResult<Void> update(@RequestBody @Validated({Update.class}) PerfProjectDTO dto){
        perfProjectService.update(dto);
        return DataResult.success();
    }
    @DeleteMapping("/remove")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.DELETE,description = "批量删除绩效项目")
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        perfProjectService.remove(ids);
        return DataResult.success();
    }

    @GetMapping("/{id}/get")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询绩效项目详情")
    public DataResult<PerfProjectDetailVO> detail(@PathVariable("id") Long id){
        return DataResult.success(perfProjectService.detail(id));
    }


}
