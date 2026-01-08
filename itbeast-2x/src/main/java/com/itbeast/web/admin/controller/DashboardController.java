package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.DashboardService;
import com.itbeast.web.admin.model.vo.PerformanceResVO;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/3/5
 */
@RestController
@RequestMapping("/admin/dashboard")
public class DashboardController {

    @Resource
    private DashboardService dashboardService;


    @GetMapping("/user/{userId}")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询个人年度绩效数据")
    public DataResult<PerformanceResVO> getUserPerformance(
            @PathVariable Long userId,
            @RequestParam String year) { // 必填参数

        return DataResult.success(dashboardService.getUserYearPerformance(userId, year));
    }

}
