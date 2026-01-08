package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 超级管理员枚举
 */
@Getter
@AllArgsConstructor
public enum SuperAdminEnum implements BaseEnums<String> {
    /**
     * 普通管理員
     */
    OA("OA", "普通管理員"),
    /**
     * 超级管理员
     */
    SA("SA", "超级管理员");

    private final String value;
    private final String desc;

}