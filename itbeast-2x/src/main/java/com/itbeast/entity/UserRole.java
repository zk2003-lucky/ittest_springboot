package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 用户和角色关联表(UserRole)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:58
 */
@Data
@TableName("user_role")
public class UserRole  {

    /**
     * id
     */
    private Long id;
    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    
}
