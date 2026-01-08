package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.enums.GeneralStatusEnum;
import com.itbeast.common.enums.MenuTypeEnum;
import com.itbeast.config.cache.RedisCache;
import com.itbeast.config.cache.RedisKeys;
import com.itbeast.config.secure.CurrentAdminUser;
import com.itbeast.converter.MenuConverter;
import com.itbeast.dao.DictTypeDao;
import com.itbeast.dao.MenuDao;
import com.itbeast.entity.Menu;
import com.itbeast.service.BasicDataService;
import com.itbeast.utils.TreeUtil;
import com.itbeast.web.admin.model.vo.DictOptionVO;
import com.itbeast.web.admin.model.vo.NavMenuVO;
import javax.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2025/1/21
 */
@Service
@Slf4j
public class BasicDataServiceImpl implements BasicDataService {
    @Resource
    private MenuDao menuDao;
    @Resource
    private CurrentAdminUser currentAdminUser;
    @Resource
    private RedisCache redisCache;
    @Resource
    private DictTypeDao dictTypeDao;
    @Override
    public List<NavMenuVO> getNavMenus() {
        try {
            List<Menu> result;
            //判断是否是超级管理员
            if(currentAdminUser.checkSuperAccount()){
                result=menuDao.selectList(new LambdaQueryWrapper<Menu>()
                        .select(Menu::getId,Menu::getParentId,Menu::getName,Menu::getIcon,Menu::getOpenWith,Menu::getIsCache,Menu::getIsFixed,Menu::getPath,Menu::getComponent)
                        .eq(Menu::getIsDeleted, DeletedEnum.NO.getValue()).eq(Menu::getStatus, GeneralStatusEnum.enable.getValue()).ne(Menu::getType, MenuTypeEnum.btn.getValue()).orderByDesc(Menu::getSort));
            }else {
                result=menuDao.getMenusByUserId(currentAdminUser.getUserId(),true,GeneralStatusEnum.enable.getValue());
            }
            return TreeUtil.buildTree(MenuConverter.instance.menuToNavMenuVO(result));
        } catch (Exception e) {
            log.error("getNavMenus error:",e);
        }
        return null;
    }

    @Override
    public List<String> getUserPerms() {
        List<String>perms;
        if(currentAdminUser.checkSuperAccount()){
            perms=menuDao.selectList(new LambdaQueryWrapper<Menu>().select(Menu::getPerm).eq(Menu::getIsDeleted,DeletedEnum.NO.getValue()).eq(Menu::getType,MenuTypeEnum.btn.getValue())).stream().map(Menu::getPerm).collect(Collectors.toList());
        }else {
            perms=menuDao.getPermsByUserId(currentAdminUser.getUserId());
        }
        return perms;
    }

    @Override
    public List<DictOptionVO> getDictTypeAll() {
        List<DictOptionVO> cacheList;
        if(redisCache.hasKey(RedisKeys.getDictTypeAllKey())){
            cacheList= redisCache.getCacheList(RedisKeys.getDictTypeAllKey(), DictOptionVO.class);
        }else {
            cacheList=dictTypeDao.getDictTypeAll();
            redisCache.setCacheList(RedisKeys.getDictTypeAllKey(),cacheList);
            redisCache.setExpire(RedisKeys.getDictTypeAllKey(), RedisKeys.DICT_TYPE_LIST_EXP, TimeUnit.HOURS);
        }
        return cacheList;
    }
}
