package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.config.validator.group.Update;
import com.itbeast.service.UserService;
import com.itbeast.web.admin.model.dto.PageUserDTO;
import com.itbeast.web.admin.model.dto.UserDTO;
import com.itbeast.web.admin.model.vo.UserDetailVO;
import com.itbeast.web.admin.model.vo.UserVO;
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
@RequestMapping("/admin/user")
public class UserController {

    @Resource
    private UserService userService;
    @PostMapping("/page")
    @MyLog(bizType = BizTypeEnum.QUERY_PAGE,description = "分页查询用户")
    @ApiSecurity
    public DataResult<PageResult<UserVO>> pageQuery(@RequestBody @Valid PageUserDTO dto){
        return DataResult.success(userService.pageQuery(dto));
    }

    @PostMapping("/create")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "新增用户")
    @ApiSecurity
    public DataResult<Void> save(@RequestBody @Valid UserDTO dto){
        userService.save(dto);
        return DataResult.success();
    }
    @GetMapping("/{userId}/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "用户详情")
    @ApiSecurity
    public DataResult<UserDetailVO> detail(@PathVariable("userId") Long userId){
        return DataResult.success(userService.detail(userId));
    }
    @PutMapping("/update")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "更新用户")
    @ApiSecurity
    public DataResult<Void> userUpdate(@RequestBody @Validated({
            Update.class
    })UserDTO dto){
        userService.update(dto);
        return DataResult.success();
    }
    @DeleteMapping("/remove")
    @MyLog(bizType = BizTypeEnum.DELETE,description = "删除用户")
    @ApiSecurity
    public DataResult<Void> remove(@RequestBody List<Long> ids){
        userService.remove(ids);
        return DataResult.success();
    }

    @PutMapping("/{userId}/pwd/reset")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "列表重置密码")
    @ApiSecurity
    public DataResult<Void> resetPwd(@PathVariable("userId") Long userId){
        userService.resetPwd(userId);
        return DataResult.success();
    }
}
