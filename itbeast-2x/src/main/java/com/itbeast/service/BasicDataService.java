package com.itbeast.service;


import com.itbeast.web.admin.model.vo.DictOptionVO;
import com.itbeast.web.admin.model.vo.NavMenuVO;

import java.util.List;

public interface BasicDataService {
    List<NavMenuVO> getNavMenus();

    List<String> getUserPerms();

    List<DictOptionVO> getDictTypeAll();


}
