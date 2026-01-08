package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum OrderStatusEnum implements BaseEnums<String> {
    BORROWED("BORROWED","已借出"),
    BORROWED_PENDING("BORROWED_PENDING","借出待确认"),
    RETURN_PENDING("RETURN_PENDING","归还待确认"),
    RETURN_CONFIRMED("RETURN_CONFIRMED","已归还"),
    ;
    private final String value;
    private final String desc;
}
