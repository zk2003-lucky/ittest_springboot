package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 用户与岗位关联表(UserPost)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:58
 */
@Data
@TableName("user_post")
public class UserPost  {

    /**
     * ID
     */
    private Long id;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 岗位ID
     */
    private Long postId;
    /**
     * 创建者
     */
    private Long creator;
    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    
}
