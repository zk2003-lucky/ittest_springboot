package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.DictDataService;
import com.itbeast.web.admin.model.dto.DictDataDTO;
import com.itbeast.web.admin.model.dto.PageDictDataDTO;
import com.itbeast.web.admin.model.vo.DictDataDetailVO;
import com.itbeast.web.admin.model.vo.DictDataVO;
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
@RequestMapping("/admin/dict")
public class DictDataController {
    @Resource
    private DictDataService dictDataService;
    @PostMapping("/data/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询数据字典标签值")
    @ApiSecurity
    public DataResult<PageResult<DictDataVO>> pageQuery(@RequestBody @Validated PageDictDataDTO dto){
        return DataResult.success(dictDataService.pageQuery(dto));
    }
    @GetMapping("/{dictCode}/data/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询数据字典标签值列表")
    @ApiSecurity
    public DataResult<List<DictDataVO>> dictDataList(@PathVariable("dictCode") String dictCode){
        return DataResult.success(dictDataService.dictDataList(dictCode));
    }
    @GetMapping("/{id}/data/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询数据字典标签值详情")
    @ApiSecurity
    public DataResult<DictDataDetailVO> detail(@PathVariable("id") Long id){
        return DataResult.success(dictDataService.detail(id));
    }
    @PutMapping("/data/update")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "修改数据字典标签值")
    @ApiSecurity
    public DataResult<Void> update(@RequestBody @Validated({Update.class}) DictDataDTO dto){
        dictDataService.update(dto);
        return DataResult.success();
    }

    @PostMapping("/data/create")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "新增数据字典标签值")
    @ApiSecurity
    public DataResult<List<DictDataVO>> save(@RequestBody @Valid DictDataDTO dto){
        dictDataService.save(dto);
        return DataResult.success();
    }
    @DeleteMapping("/data/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "批量删除数据字典标签值")
    @ApiSecurity
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        dictDataService.remove(ids);
        return DataResult.success();
    }


}
