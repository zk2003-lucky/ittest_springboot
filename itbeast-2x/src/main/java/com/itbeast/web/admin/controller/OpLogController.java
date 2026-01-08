package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.OperationLogService;
import com.itbeast.web.admin.model.dto.PageOperationLogDTO;
import com.itbeast.web.admin.model.vo.OperationLogVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/26
 */
@RestController
@RequestMapping("/admin/log")
public class OpLogController {
    @Resource
    private OperationLogService operationLogService;

    @PostMapping("/op/get")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询操作日志",isSaveResponseData = false)
    public DataResult<PageResult<OperationLogVO>> pageQuery(@RequestBody @Valid PageOperationLogDTO dto){
        return DataResult.success(operationLogService.pageQuery(dto));
    }

    @DeleteMapping("/op/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除操作日志")
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        operationLogService.remove(ids);
        return DataResult.success();
    }



}
