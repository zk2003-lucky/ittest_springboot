package com.itbeast.web.common.controller;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.enums.BizTypeEnum;
import com.itbeast.config.annotation.ApiSecurity;
import com.itbeast.config.annotation.MyLog;
import com.itbeast.service.CommonService;
import com.itbeast.web.common.model.vo.CaptchaVO;
import javax.annotation.Resource;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/12/1
 */
@RestController
@RequestMapping("/common")
public class CommonController {
    @Resource
    private CommonService commonService;

    @PostMapping("/image/create")
    @MyLog(bizType = BizTypeEnum.UPLOAD,description =  "图片上传",isSaveRequestData = false)
    public DataResult<String> uploadImage(@RequestParam("file") MultipartFile file){
        return DataResult.success(commonService.uploadImage(file));
    }

    @ApiSecurity
    @GetMapping("/captcha/get")
    @MyLog(bizType = BizTypeEnum.QUERY,description = "获取图文验证码")
    public DataResult<CaptchaVO> getCaptcha(@RequestParam(defaultValue = "100",required = false)Integer width, @RequestParam(defaultValue = "100",required = false)Integer height){
        return DataResult.success(commonService.getCaptcha(width, height));
    }

}
