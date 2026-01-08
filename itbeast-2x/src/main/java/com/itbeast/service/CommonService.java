package com.itbeast.service;

import com.itbeast.web.common.model.vo.CaptchaVO;
import org.springframework.web.multipart.MultipartFile;

public interface CommonService {

    String uploadImage(MultipartFile multipartFile);

    CaptchaVO getCaptcha(Integer width, Integer height);

    void verifyCaptchaCode(String captchaToken,String captcha);

}
