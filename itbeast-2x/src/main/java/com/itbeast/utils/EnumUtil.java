package com.itbeast.utils;



import com.itbeast.common.base.BaseEnums;

import java.util.Arrays;
import java.util.Objects;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/11/16
 */
public class EnumUtil {
    /**
     * 根据值获取枚举
     * @param value
     * @param clazz
     * @return
     * @param <T> 枚举
     */
    public static <T extends BaseEnums<?>> T getEnumByValue(Object value, Class<T> clazz) {

        if (value == null) {
            return null;
        }

        T[] enumConstants = clazz.getEnumConstants(); // 获取类型下的所有枚举
        return Arrays.stream(enumConstants)
                .filter(e -> Objects.equals(e.getValue(), value))
                .findFirst()
                .orElse(null);
    }


    /**
     * 根据文本标签获取值
     * @param value
     * @param clazz
     * @return
     * @param <T> 枚举
     */
    public static <T extends BaseEnums<?>> String getLabelByValue(Object value, Class<T> clazz) {
        if (value == null) {
            return null;
        }
        T[] enumConstants = clazz.getEnumConstants(); // 获取类型下的所有枚举
        T matchEnum = Arrays.stream(enumConstants)
                .filter(e -> Objects.equals(e.getValue(), value))
                .findFirst()
                .orElse(null);

        String label = null;
        if (matchEnum != null) {
            label = matchEnum.getDesc();
        }
        return label;
    }


    /**
     * 根据文本标签获取值
     * @param label
     * @param clazz
     * @return
     * @param <T>
     */
    public static <T extends BaseEnums<?>> Object getValueByLabel(String label, Class<T> clazz) {
        if (label == null) {
            return null;
        }
        T[] enumConstants = clazz.getEnumConstants(); // 获取类型下的所有枚举
        T matchEnum = Arrays.stream(enumConstants)
                .filter(e -> Objects.equals(e.getDesc(), label))
                .findFirst()
                .orElse(null);

        Object value = null;
        if (matchEnum != null) {
            value = matchEnum.getValue();
        }
        return value;
    }

}
