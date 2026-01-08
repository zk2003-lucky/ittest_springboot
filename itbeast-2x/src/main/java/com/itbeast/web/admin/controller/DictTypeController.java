package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.DictTypeService;
import com.itbeast.web.admin.model.dto.DictTypeDTO;
import com.itbeast.web.admin.model.dto.PageDictTypeDTO;
import com.itbeast.web.admin.model.vo.DictTypeDetailVO;
import com.itbeast.web.admin.model.vo.DictTypeVO;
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
@RequestMapping("/admin/dict")
public class DictTypeController {
    @Resource
    private DictTypeService dictTypeService;

    @ApiSecurity
    @PostMapping("/type/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询数据字典类型")
    public DataResult<PageResult<DictTypeVO>> pageQuery(@RequestBody @Validated PageDictTypeDTO dto){
        return DataResult.success(dictTypeService.pageQuery(dto));
    }


    @PostMapping("/type/create")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新增数据字典类型")
    public DataResult<Void> save(@RequestBody @Valid DictTypeDTO dto){
        dictTypeService.save(dto);
        return DataResult.success();
    }
    @PutMapping("/type/update")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "更新数据字典类型")
    public DataResult<Void> update(@RequestBody @Validated({Update.class}) DictTypeDTO dto){
        dictTypeService.update(dto);
        return DataResult.success();
    }
    @DeleteMapping("/type/remove")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.DELETE,description = "批量删除数据字典类型")
    public DataResult<Void> remove(@RequestBody List<String> dictCodes){
        dictTypeService.remove(dictCodes);
        return DataResult.success();
    }

    @GetMapping("/{id}/type/get")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询数据字典类型详情")
    public DataResult<DictTypeDetailVO> detail(@PathVariable("id") Long id){
        return DataResult.success(dictTypeService.detail(id));
    }
    @DeleteMapping("/type/refresh")
    @ApiSecurity
    @MyLog(bizType = BizTypeEnum.DELETE,description = "刷新数据字典缓存")
    public DataResult<Void> refreshDictCache(){
        dictTypeService.refreshDictCache();
        return DataResult.success();
    }

}
