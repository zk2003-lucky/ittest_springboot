package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 公告信息表(Notice)表实体类
 *
 * @author 李欣锐
 * @since 2025-02-13 13:37:50
 */
@Data
@TableName("notice")
public class Notice  {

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
