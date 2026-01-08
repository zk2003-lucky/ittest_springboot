package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum DeletedEnum implements BaseEnums<String> {
    YES("Y","是"),
    NO("N","否")
    ;
    private final  String value;
    private final String desc;
}
