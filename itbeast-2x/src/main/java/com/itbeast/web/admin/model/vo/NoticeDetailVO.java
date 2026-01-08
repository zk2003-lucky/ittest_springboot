package com.itbeast.web.admin.model.vo;

import lombok.Data;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Data
public class NoticeDetailVO {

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

}
