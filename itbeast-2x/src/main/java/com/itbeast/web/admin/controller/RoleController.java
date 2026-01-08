package com.itbeast.web.admin.controller;


import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.RoleService;
import com.itbeast.web.admin.model.dto.PageRoleDTO;
import com.itbeast.web.admin.model.dto.RoleDTO;
import com.itbeast.web.admin.model.vo.RoleDetailVO;
import com.itbeast.web.admin.model.vo.RoleOptionVO;
import com.itbeast.web.admin.model.vo.RoleVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@RestController
@RequestMapping("/admin/role")
public class RoleController {

    @Resource
    private RoleService roleService;
    @PostMapping("/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询角色")
    public DataResult<PageResult<RoleVO>> pageQuery(@RequestBody @Valid PageRoleDTO dto){
        return DataResult.success(roleService.pageQuery(dto));
    }

    @PostMapping("/create")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新曾角色")
    public DataResult<Void> save(@RequestBody @Valid RoleDTO dto){
        roleService.save(dto);
        return DataResult.success();
    }

    @GetMapping("/{roleId}/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询角色详情")
    public DataResult<RoleDetailVO> detail(@PathVariable("roleId") Long roleId){
        return DataResult.success(roleService.detail(roleId));
    }

    @PutMapping("/update")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "编辑角色")
    public DataResult<Void> update(@RequestBody @Validated({
            Update.class
    }) RoleDTO dto){
        roleService.update(dto);
        return DataResult.success();
    }

    @DeleteMapping("/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除角色")
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        roleService.remove(ids);
        return DataResult.success();
    }


    @GetMapping("/option/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询角色列表")
    public DataResult<List<RoleOptionVO>> options(@RequestParam(required = false) String pattern){
        return DataResult.success(roleService.options(pattern));
    }

}
