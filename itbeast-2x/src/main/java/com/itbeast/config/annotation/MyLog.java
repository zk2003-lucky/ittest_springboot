package com.itbeast.config.annotation;


import com.itbeast.common.enums.BizTypeEnum;

import java.lang.annotation.*;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/7/10
 */
//指定了这个注解可以应用于方法、字段、注解类型、构造函数、参数和类型使用等多种元素类型
@Target({ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface MyLog {


    /**
     * 业务描述
     */
     String description() default "";

     /**
     * 操作业务类型
     */
     BizTypeEnum bizType() default BizTypeEnum.OTHER;
    /**
     * 是否保存请求的参数
     */
    boolean isSaveRequestData() default true;


    /**
     * 是否保存响应的参数
     */
     boolean isSaveResponseData() default true;

}