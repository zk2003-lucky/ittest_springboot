package com.itbeast.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
/**
 * 角色和菜单关联表(RoleMenu)表实体类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Data
@TableName("role_menu")
public class RoleMenu  {

    /**
     * id
     */
    private Long id;
    /**
     * 角色ID
     */
    private Long roleId;
    /**
     * 菜单ID
     */
    private Long menuId;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    
}
