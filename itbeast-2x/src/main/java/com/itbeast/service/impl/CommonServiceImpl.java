package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.constants.SystemConstant;
import com.itbeast.common.enums.DateFormatterEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.cache.RedisCache;
import com.itbeast.config.cache.RedisKeys;
import com.itbeast.config.properties.ItBeastProperties;
import com.itbeast.service.CommonService;
import com.itbeast.utils.DateUtil;
import com.itbeast.utils.FileUtil;
import com.itbeast.utils.RegexUtil;
import com.itbeast.web.common.model.vo.CaptchaVO;
import com.wf.captcha.SpecCaptcha;
import com.wf.captcha.base.Captcha;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/12/4
 */
@Service
@Slf4j
public class CommonServiceImpl implements CommonService {
    @Resource
    private ItBeastProperties itBeastProperties;

    @Resource
    private RedisCache redisCache;

    @Override
    public String uploadImage(MultipartFile multipartFile) {
        //校验头像图片格式
        if(!RegexUtil.isImageValid(multipartFile.getOriginalFilename())){
            throw new BizException(ResponseCode.UPLOAD_IMAGE_FORMAT_ERROR);
        }
        String extensionName=(multipartFile.getOriginalFilename().substring(multipartFile.getOriginalFilename().lastIndexOf(".") + 1).toLowerCase());
        String dateFolder = DateUtil.format(LocalDateTime.now(), DateFormatterEnum.PURE_DATE_PATTERN);
        String targetFileName = MessageFormat.format("{0}.{1}", IdWorker.getIdStr(), extensionName);
        String ossPath=(MessageFormat.format("/{0}/{1}", dateFolder,targetFileName));
        Path targetPath= Paths.get(itBeastProperties.getStorage().getLocal().getStoragePath(), ossPath);
        try {
            FileUtil.createFilePath(targetPath.getParent());
            Files.write(targetPath, multipartFile.getBytes());
        } catch (IOException e) {
            log.error("upload error:{}",e.getMessage());
        }
        return ossPath;
    }

    @Override
    public CaptchaVO getCaptcha(Integer width, Integer height) {
        SpecCaptcha specCaptcha=new SpecCaptcha(width,height);
        specCaptcha.setLen(5);
        specCaptcha.setCharType(Captcha.TYPE_DEFAULT);
        CaptchaVO result=new CaptchaVO();
        result.setCaptchaToken(IdWorker.getIdStr());
        result.setCaptchaImageBase64(specCaptcha.toBase64());
        //保存验证码到redis,并设置过期时间5分钟
        redisCache.setCacheObject(RedisKeys.getSendCaptchaKey(result.getCaptchaToken()),specCaptcha.text(), SystemConstant.CAPTCHA_EXP, TimeUnit.MINUTES);
        return result;
    }
    private Boolean validateCode(String key,String code){
        return code.equalsIgnoreCase(redisCache.getCacheObject(key, String.class));
    }

    /**
     * 封装图文验证码校验方法
     */
    public void verifyCaptchaCode(String captchaToken,String captcha){
        if(!validateCode(RedisKeys.getSendCaptchaKey(captchaToken),captcha)){
            //删除redis图文验证码key
            redisCache.delete(RedisKeys.getSendCaptchaKey(captchaToken));
            throw new BizException(ResponseCode.CAPTCHA_ERROR);
        }
        //删除redis图文验证码key
        redisCache.delete(RedisKeys.getSendCaptchaKey(captchaToken));
    }
}
