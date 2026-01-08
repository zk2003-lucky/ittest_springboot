package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 操作日志记录(OperationLog)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Data
@TableName("operation_log")
public class OperationLog  {

    /**
     * 主键
     */
    private Long id;
    /**
     * 业务描述
     */
    private String description;
    /**
     * 操作人
     */
    private String createName;

    /**
     * 业务类型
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
     * 状态  （FAIL:禁用；SUCCESS:启用）
     */
    private String status;
    /**
     * 相应结果
     */
    private String result;
    /**
     * 逻辑删除标识(N-未删除；Y-已删除)
     */
    private String isDeleted;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;
    /**
     * 创建者
     */
    private Long creator;
    /**
     * 更新者
     */
    private Long updater;

    
}
