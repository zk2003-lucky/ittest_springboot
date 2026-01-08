package com.itbeast.web.admin.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.PersonalCenterService;
import com.itbeast.web.admin.model.dto.ProfileDTO;
import com.itbeast.web.admin.model.dto.PwdDTO;
import com.itbeast.web.admin.model.vo.ProfileVO;
import javax.annotation.Resource;
import javax.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/22
 */
@RestController
@RequestMapping("/admin/personal")
@Validated
public class PersonalCenterController {

    @Resource
    private PersonalCenterService personalCenterService;
    @GetMapping("/profile/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "查询个人基本资料")
    public DataResult<ProfileVO> getProfile(){
        return DataResult.success(personalCenterService.getProfile());
    }


    @PutMapping("/profile/update")
    @MyLog(bizType = BizTypeEnum.INSERT,description = "更新个人信息")
    public DataResult<Void> updateProfile(@RequestBody @Valid ProfileDTO dto){
        personalCenterService.updateProfile(dto);
        return DataResult.success();
    }

    @PostMapping("/avatar/create")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "更新头像",isSaveRequestData = false)
    public DataResult<String> uploadAvatar(@RequestParam("file") MultipartFile file){
        return DataResult.success(personalCenterService.uploadAvatar(file));
    }

    @PostMapping("/pwd/update")
    @MyLog(bizType = BizTypeEnum.UPDATE,description = "更新密码")
    public DataResult<Void> updatePwd(@RequestBody @Valid PwdDTO dto){
        personalCenterService.updatePwd(dto);
        return DataResult.success();
    }


}
