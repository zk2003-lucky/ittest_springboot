package com.itbeast.common.enums;



import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum MenuTypeEnum implements BaseEnums<String> {
    directory("DIR","目录"),
    menu("MNU","菜单"),
    btn("BTN","按钮")
    ;
    private final  String value;
    private final String desc;
}