package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.BasicDataService;
import com.itbeast.web.admin.model.vo.DictOptionVO;
import com.itbeast.web.admin.model.vo.NavMenuVO;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/21
 */
@RestController
@RequestMapping("/admin/basic/data")
public class BasicDataController {

    @Resource
    private BasicDataService basicDataService;


    @GetMapping("/nav/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询导航栏菜单")
    public DataResult<List<NavMenuVO>> getNavMenus(){
        return DataResult.success(basicDataService.getNavMenus());
    }

    @GetMapping("/perm/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询用户拥有的权限编码集合")
    public DataResult<List<String>> getPerms(){
        return DataResult.success(basicDataService.getUserPerms());
    }

    @GetMapping("/type/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST, description = "查询所有的字典类型")
    public DataResult<List<DictOptionVO>> getDictTypeAll() {
        return DataResult.success(basicDataService.getDictTypeAll());
    }
}
