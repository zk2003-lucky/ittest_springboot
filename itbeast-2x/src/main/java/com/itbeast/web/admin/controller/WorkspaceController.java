package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.WorkspaceService;
import com.itbeast.web.admin.model.vo.BizDataVO;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/21
 */
@RestController
@RequestMapping("/admin/workspace")
public class WorkspaceController {
    @Resource
    private WorkspaceService workSpaceService;
    @GetMapping("/biz/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询业务数据")
    public DataResult<BizDataVO> getBizData(){
        return DataResult.success(workSpaceService.getBizData());
    }


}
