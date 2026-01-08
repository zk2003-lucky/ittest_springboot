package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 岗位信息表(Post)表实体类
 *
 * @author 李欣锐
 * @since 2025-03-03 14:21:28
 */
@Data
@TableName("post")
public class Post  {

    /**
     * 岗位ID
     */
    private Long id;
    /**
     * 岗位编码
     */
    private String postCode;
    /**
     * 岗位名称
     */
    private String postName;
    /**
     * 显示顺序
     */
    private Integer postSort;
    /**
     * 部门状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;
    /**
     * 逻辑删除标识(N-未删除；Y-已删除)
     */
    private String isDeleted;
    /**
     * 创建者
     */
    private Long creator;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;
    /**
     * 更新者
     */
    private Long updater;
    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

    
}
