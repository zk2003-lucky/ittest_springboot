package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/19
 */
@Getter
@AllArgsConstructor
public enum MemberUserStatusEnum implements BaseEnums<String> {
    enable("ENABLE","启用"),
    disable("DISABLE","封号"),
    SILENCE("SILENCE","禁言"),
    ;
    private final String value;
    private final String desc;
}
