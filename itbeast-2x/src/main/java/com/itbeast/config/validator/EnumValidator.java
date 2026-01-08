package com.itbeast.config.validator;

import com.itbeast.common.base.BaseEnums;
import com.itbeast.config.annotation.EnumAnnotation;
import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/7
 */
public class EnumValidator implements ConstraintValidator<EnumAnnotation, Object> {

    private BaseEnums<?>[] enumsClass;
    @Override
    public void initialize(EnumAnnotation constraintAnnotation) {
        enumsClass=constraintAnnotation.enumClass().getEnumConstants();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        //空和空字符串不校验
        if(Objects.isNull(value)||! StringUtils.hasLength(value.toString())){
            return true;
        }
        //拿到所有枚举常量进行遍历，只要与一个枚举常量匹配上返回true说明验证通过，反之失败
        return Arrays.stream(enumsClass).anyMatch(enumsValue-> Objects.equals(enumsValue.getValue(),value));
    }
}
