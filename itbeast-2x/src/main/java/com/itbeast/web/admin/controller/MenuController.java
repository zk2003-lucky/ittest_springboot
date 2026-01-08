package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.MenuService;
import com.itbeast.web.admin.model.dto.MenuDTO;
import com.itbeast.web.admin.model.dto.MenuQueryDTO;
import com.itbeast.web.admin.model.vo.MenuDetailVO;
import com.itbeast.web.admin.model.vo.MenuOptionVO;
import com.itbeast.web.admin.model.vo.MenuVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/25
 */
@RestController
@RequestMapping("/admin")
public class MenuController {
    @Resource
    private MenuService menuService;
    @PostMapping("/menu/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询菜单列表")
    public DataResult<List<MenuVO>> listData(@RequestBody MenuQueryDTO dto){
        return DataResult.success(menuService.listData(dto));
    }

    @PostMapping("/menu/create")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新曾菜单")
    public DataResult<Void> save(@RequestBody @Valid MenuDTO dto){
        menuService.save(dto);
        return DataResult.success();
    }

    @GetMapping("/{menuId}/menu/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询菜单详情")
    public DataResult<MenuDetailVO> detail(@PathVariable("menuId") Long menuId){
        return DataResult.success(menuService.detail(menuId));
    }

    @PutMapping("/menu/update")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "编辑菜单")
    public DataResult<Void> update(@RequestBody @Validated({
            Update.class
    }) MenuDTO dto){
        menuService.update(dto);
        return DataResult.success();
    }

    @DeleteMapping("/{menuId}/menu/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除菜单")
    public DataResult<Void> remove(@PathVariable("menuId") Long menuId){
        menuService.remove(menuId);
        return DataResult.success();
    }
    /**
     * 菜单选项树接口
     * @return
     */
    @GetMapping("/menu/option/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询菜单选项树")
    public DataResult<List<MenuOptionVO>> options(@RequestParam(required = false,defaultValue = "true")boolean includeRoot, @RequestParam(required = false,defaultValue = "true")boolean excludeBtn, @RequestParam(required = false)Long menuId){
        return DataResult.success(menuService.options(includeRoot,excludeBtn,menuId));
    }

}
