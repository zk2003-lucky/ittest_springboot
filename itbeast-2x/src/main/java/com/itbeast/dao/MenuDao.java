package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.Menu;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 菜单管理(Menu)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
public interface MenuDao extends BaseMapper<Menu> {

    List<Menu> getMenusByUserId(@Param("userId") Long userId,@Param("excludeBtn")  boolean excludeBtn,@Param("status")  String status);

    List<String> getPermsByUserId(@Param("userId") Long userId);

    List<Long> getLeafIds(@Param("ids") List<Long> ids);
}

