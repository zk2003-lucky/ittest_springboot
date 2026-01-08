package com.itbeast.web.admin.model.vo;


import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Data
public class OperationLogVO {

    /**
     * 主键
     */
    private Long id;
    /**
     * 操作动作
     */
    private String description;
    /**
     * 操作人
     */
    private String createName;

    /**
     * 操作类型（OTHER:其它 INSERT:新增 UPDATE:修改 DELETE:删除）
     */
    private String operationType;


    /**
     * 后端接口方法名称
     */
    private String method;
    /**
     * 请求方式
     */
    private String requestMethod;
    /**
     * 响应时间
     */
    private Long costTime;
    /**
     * 请求接口地址
     */
    private String requestUrl;
    /**
     * 请求参数
     */
    private String requestParam;
    /**
     * 操作ip
     */
    private String ip;
    /**
     * ip详细信息
     */
    private String ipAddress;
    /**
     * 浏览器
     */
    private String browser;
    /**
     * 浏览器版本号
     */
    private String browserVersion;
    /**
     * 操作人系统
     */
    private String os;
    /**
     * 状态  FAIL：失败   SUCCESS：成功
     */
    private String status;

    /**
     * 响应结果
     */
    private String result;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;


}
