package com.itbeast.utils;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum JwtTypeEnum implements BaseEnums<String> {
    ASSESS("ASSESS","业务token"),
    REFRESH("REFRESH","刷新token");
    private final String value;
    private final String desc;
}