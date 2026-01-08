package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.entity.Menu;
import com.itbeast.web.admin.model.dto.MenuDTO;
import com.itbeast.web.admin.model.dto.MenuQueryDTO;
import com.itbeast.web.admin.model.vo.MenuDetailVO;
import com.itbeast.web.admin.model.vo.MenuOptionVO;
import com.itbeast.web.admin.model.vo.MenuVO;

import java.util.List;

/**
 * 菜单管理(Menu)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
public interface MenuService extends IService<Menu> {

    List<MenuVO> listData(MenuQueryDTO dto);

    void save(MenuDTO dto);

    MenuDetailVO detail(Long menuId);

    void update(MenuDTO dto);

    void remove(Long menuId);

    List<MenuOptionVO> options(boolean includeRoot, boolean excludeBtn, Long menuId);
}

