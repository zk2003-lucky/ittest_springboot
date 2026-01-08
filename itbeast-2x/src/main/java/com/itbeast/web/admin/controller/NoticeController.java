package com.itbeast.web.admin.controller;


import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.NoticeService;
import com.itbeast.web.admin.model.dto.NoticeDTO;
import com.itbeast.web.admin.model.dto.PageNoticeDTO;
import com.itbeast.web.admin.model.vo.NoticeDetailVO;
import com.itbeast.web.admin.model.vo.NoticeVO;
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
@RequestMapping("/admin/notice")
public class NoticeController {

    @Resource
    private NoticeService noticeService;
    @PostMapping("/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询公告")
    public DataResult<PageResult<NoticeVO>> pageQuery(@RequestBody @Valid PageNoticeDTO dto){
        return DataResult.success(noticeService.pageQuery(dto));
    }

    @PostMapping("/create")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新曾公告")
    public DataResult<Void> save(@RequestBody @Valid NoticeDTO dto){
        noticeService.save(dto);
        return DataResult.success();
    }

    @GetMapping("/{noticeId}/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询公告详情")
    public DataResult<NoticeDetailVO> detail(@PathVariable("noticeId") Long noticeId){
        return DataResult.success(noticeService.detail(noticeId));
    }

    @PutMapping("/update")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "编辑公告")
    public DataResult<Void> update(@RequestBody @Validated({
            Update.class
    }) NoticeDTO dto){
        noticeService.update(dto);
        return DataResult.success();
    }

    @DeleteMapping("/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除公告")
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        noticeService.remove(ids);
        return DataResult.success();
    }



}
