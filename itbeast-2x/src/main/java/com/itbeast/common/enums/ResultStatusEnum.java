package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultStatusEnum implements BaseEnums<String> {
    SUCCESS("SUCCESS","成功"),
    FAIL("FAIL","失败")
    ;
    private final String value;
    private final String desc;
}
