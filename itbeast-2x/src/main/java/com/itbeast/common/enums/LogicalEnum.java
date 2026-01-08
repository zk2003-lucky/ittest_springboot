package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LogicalEnum implements BaseEnums<String> {
    AND("AND", "AND运算符"),
    OR("OR", "OR运算符")
    ;
    private final String value;
    private final String desc;
}