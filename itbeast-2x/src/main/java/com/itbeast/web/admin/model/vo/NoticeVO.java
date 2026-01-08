package com.itbeast.web.admin.model.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Data
public class NoticeVO {
    /**
     * id
     */
    private Long id;
    /**
     * 标题
     */
    private String title;
    /**
     * 内容
     */
    private String content;


    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

}
