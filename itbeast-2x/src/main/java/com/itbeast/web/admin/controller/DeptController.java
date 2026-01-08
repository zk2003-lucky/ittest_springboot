package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.DeptService;
import com.itbeast.web.admin.model.dto.DeptDTO;
import com.itbeast.web.admin.model.dto.DeptQueryDTO;
import com.itbeast.web.admin.model.vo.DeptDetailVO;
import com.itbeast.web.admin.model.vo.DeptOptionVO;
import com.itbeast.web.admin.model.vo.DeptVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/15
 */
@RestController
@RequestMapping("/admin")
public class DeptController {
    @Resource
    private DeptService deptService;
    @PostMapping("/dept/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询部门列表")
    public DataResult<List<DeptVO>> listData(@RequestBody DeptQueryDTO dto){
        return DataResult.success(deptService.listData(dto));
    }

    @PostMapping("/dept/create")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新曾部门")
    public DataResult<Void> save(@RequestBody @Valid DeptDTO dto){
        deptService.save(dto);
        return DataResult.success();
    }

    @GetMapping("/{deptId}/dept/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询部门详情")
    public DataResult<DeptDetailVO> detail(@PathVariable("deptId") Long deptId){
        return DataResult.success(deptService.detail(deptId));
    }

    @PutMapping("/dept/update")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "编辑部门")
    public DataResult<Void> update(@RequestBody @Validated({
            Update.class
    }) DeptDTO dto){
        deptService.update(dto);
        return DataResult.success();
    }

    @DeleteMapping("/{deptId}/dept/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除部门")
    public DataResult<Void> remove(@PathVariable("deptId") Long deptId){
        deptService.remove(deptId);
        return DataResult.success();
    }
    /**
     * 菜单选项树接口
     * @return
     */
    @GetMapping("/dept/option/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询部门选项树")
    public DataResult<List<DeptOptionVO>> options(@RequestParam(required = false)Long id, @RequestParam(required = false)boolean includeRoot){
        return DataResult.success(deptService.options(id,includeRoot));
    }
}
