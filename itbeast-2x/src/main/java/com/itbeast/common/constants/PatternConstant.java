package com.itbeast.common.constants;

public class PatternConstant {
    /**
     * 手机正则表达式
     */
    public static final String PHONE_REGEXP="^1(3\\d|4[5-9]|5[0-35-9]|6[2567]|7[0-8]|8\\d|9[0-35-9])\\d{8}$";

    /**
     * 邮箱正则表达式
     */
    public static final String EMAIL_REGEXP="^[A-Za-z0-9\\u4e00-\\u9fa5]+@[a-zA-Z0-9_-]+(\\.[a-zA-Z0-9_-]+)+$";
    /**
     * 密码校验
     * 以字母开头，长度在6~18之间，只能包含字母、数字和下划线
     */
    public static final String PASSWORD_REGEXP="^[a-zA-Z]\\w{5,17}$";

    /**
     * 图片正则
     */
    public static final String IMAGE_REGEXP=".+\\.(jpg|jpeg|png)$";
}