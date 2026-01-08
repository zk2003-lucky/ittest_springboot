package com.itbeast.utils;

import com.itbeast.common.constants.PatternConstant;
import org.springframework.util.StringUtils;

/**
 * @description:
 * @author: 李欣锐
 * @date: 2024/1/7
 **/
public class RegexUtil {
    /**
     * 是否是无效手机格式
     * @param mobile 要校验的手机号
     * @return true:符合，false：不符合
     */
    public static boolean mobileInvalid(String mobile){
        return isMatch(mobile, PatternConstant.PHONE_REGEXP);
    }
    /**
     * 是否是无效邮箱格式
     * @param email 要校验的邮箱
     * @return true:符合，false：不符合
     */
    public static boolean emailInvalid(String email){
        return isMatch(email, PatternConstant.EMAIL_REGEXP);
    }

    // 校验是否不符合正则格式
    private static boolean isMatch(String str, String regex){
        return str.matches(regex);
    }

    /**
     * 校验是否为图片
     * @param fileName
     * @return
     */
    public static boolean isImageValid(String fileName) {
        if(!StringUtils.hasLength(fileName)){
            return false;
        }
        return isMatch(fileName.toLowerCase(),PatternConstant.IMAGE_REGEXP);
    }

}
