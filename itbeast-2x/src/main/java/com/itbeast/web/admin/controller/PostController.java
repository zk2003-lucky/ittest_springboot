package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.PostService;
import com.itbeast.web.admin.model.dto.PagePostDTO;
import com.itbeast.web.admin.model.dto.PostDTO;
import com.itbeast.web.admin.model.vo.PostDetailVO;
import com.itbeast.web.admin.model.vo.PostVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/4/10
 */
@RestController
@RequestMapping("/admin/post")
public class PostController {
    @Resource
    private PostService postService;
    @PostMapping("/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询岗位")
    public DataResult<PageResult<PostVO>> pageQuery(@RequestBody @Valid PagePostDTO dto) {
        return DataResult.success(postService.pageQuery(dto));
    }

    @PostMapping("/create")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新增岗位")
    public DataResult<Void> save(@RequestBody @Valid PostDTO dto) {
        postService.save(dto);
        return DataResult.success();
    }

    @GetMapping("/{postId}/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询岗位详情")
    public DataResult<PostDetailVO> detail(@PathVariable("postId") Long postId) {
        return DataResult.success(postService.detail(postId));
    }

    @PutMapping("/update")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "更新岗位")
    public DataResult<Void> update(@RequestBody @Validated({Update.class}) PostDTO dto) {
        postService.update(dto);
        return DataResult.success();
    }

    @DeleteMapping("/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除岗位")
    public DataResult<Void> remove(@RequestBody List<Long> postIds) {
        postService.remove(postIds);
        return DataResult.success();
    }

    @GetMapping("/option/list")
    @MyLog(bizType = BizTypeEnum.QUERY_LIST,description = "查询岗位列表信息")
    public DataResult<List<PostVO> > options(@RequestParam(required = false)String pattern) {
        return DataResult.success(postService.options(pattern));
    }
}
