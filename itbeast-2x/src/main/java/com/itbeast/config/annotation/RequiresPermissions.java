package com.itbeast.config.annotation;

import com.itbeast.common.enums.LogicalEnum;

import java.lang.annotation.*;

@Target({ElementType.TYPE, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface RequiresPermissions {

    String[] value();

    LogicalEnum logical() default LogicalEnum.AND;
}
