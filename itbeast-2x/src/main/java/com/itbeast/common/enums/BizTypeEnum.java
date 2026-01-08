package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BizTypeEnum implements BaseEnums<String> {

    /**
     * 回调
     */
    CALLBACK("CALLBACK", "回调"),
    /**
     * 登录
     */
    LOGIN("LOGIN", "登录"),
    /**
     * 登出
     */
    LOGOUT("LOGOUT", "登出"),
    /**
     * 刷新token
     */
    REFRESH_TOKEN("REFRESH_TOKEN", "刷新token"),

    /**
     * 注册
     */
    REGISTER("REGISTER", "注册"),
    /**
     * 新增数据
     */
    INSERT("SAVE","新增数据"),
    /**
     * 更新数据
     */
    UPDATE("UPDATE","更新数据"),

    /**
     * 批量导入
     */
    IMPORT("IMPORT","导入"),
    /**
     * 批量导出
     */
    EXPORT("EXPORT","导出"),
    /**
     * 删除
     */
    DELETE("DELETE","删除数据"),
    /**
     * 列表查询
     */
    QUERY_LIST("QUERY_LIST","列表查询"),
    /**
     * 分页查询
     */
    QUERY_PAGE("QUERY_PAGE","分页查询"),
    /**
     * 查询
     */
    QUERY("QUERY","查询"),

    /**
     * 附件下载
     */
    DOWNLOAD("DOWNLOAD","附件下载"),
    /**
     * 文件上传
     */
    UPLOAD("UPLOAD","文件上传"),

    /**
     * 预览
     */
    PREVIEW("PREVIEW","预览"),
    /**
     * 其他
     */
    OTHER("OTHER","其他");



    private final String value;

    private final String desc;
}
