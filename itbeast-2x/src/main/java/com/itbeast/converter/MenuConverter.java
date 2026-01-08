package com.itbeast.converter;

import com.itbeast.entity.Menu;
import com.itbeast.web.admin.model.dto.MenuDTO;
import com.itbeast.web.admin.model.vo.MenuDetailVO;
import com.itbeast.web.admin.model.vo.MenuOptionVO;
import com.itbeast.web.admin.model.vo.MenuVO;
import com.itbeast.web.admin.model.vo.NavMenuVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/27
 */
@Mapper
public interface MenuConverter {
    MenuConverter instance= Mappers.getMapper(MenuConverter.class);

    List<NavMenuVO> menuToNavMenuVO(List<Menu> list);

    List<MenuVO> menuToMenuVo(List<Menu> list);


    Menu menuDtoToMenu(MenuDTO dto);


    MenuDetailVO menuToMenuDetailVo(Menu menu);

    List<MenuOptionVO> menuToMenuOptionVO(List<Menu> result);
}
