package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.constants.SystemConstant;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.enums.MenuTypeEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.converter.MenuConverter;
import com.itbeast.dao.MenuDao;
import com.itbeast.entity.Menu;
import com.itbeast.service.MenuService;
import com.itbeast.utils.TreeUtil;
import com.itbeast.web.admin.model.dto.MenuDTO;
import com.itbeast.web.admin.model.dto.MenuQueryDTO;
import com.itbeast.web.admin.model.vo.MenuDetailVO;
import com.itbeast.web.admin.model.vo.MenuOptionVO;
import com.itbeast.web.admin.model.vo.MenuVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


/**
 * 菜单管理(Menu)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Service
public class MenuServiceImpl extends ServiceImpl<MenuDao, Menu> implements MenuService {

    @Override
    public List<MenuVO> listData(MenuQueryDTO dto) {
        List<Menu> result=list(new LambdaQueryWrapper<Menu>().like(StringUtils.hasLength(dto.getName()),Menu::getName,dto.getName())
                .eq(StringUtils.hasLength(dto.getStatus()),Menu::getStatus,dto.getStatus())
                .eq(Menu::getIsDeleted, DeletedEnum.NO.getValue())
                .orderByDesc(Menu::getSort));
        return TreeUtil.buildTree(MenuConverter.instance.menuToMenuVo(result));
    }

    private void verifyForm(Menu menu, Menu parent) {
        switch (menu.getType()) {
            case "DIR":
            case "MNU":
                if (parent != null && !Objects.equals(parent.getType(), MenuTypeEnum.directory.getValue())) {
                    throw new BizException(ResponseCode.MENU_TYPE_ERROR);
                }
                break;
            case "BTN":
                if (parent == null || !Objects.equals(parent.getType(), MenuTypeEnum.menu.getValue())) {
                    throw new BizException(ResponseCode.MENU_TYPE_BTN_ERROR);
                }
                break;
        }
    }
    @Override
    public void save(MenuDTO dto) {
        Menu menu=MenuConverter.instance.menuDtoToMenu(dto);
        Menu parent=getById(dto.getParentId());
        verifyForm(menu,parent);
        if(!save(menu)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public MenuDetailVO detail(Long menuId) {
        Menu menu=getById(menuId);
        if(menu==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }

        return MenuConverter.instance.menuToMenuDetailVo(menu);
    }

    @Override
    public void update(MenuDTO dto) {
        Menu menu=MenuConverter.instance.menuDtoToMenu(dto);
        Menu original=getById(menu.getId());
        if(original==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        //如果层级发生了变更需要维护所有子集层级关系
        if(!Objects.equals(original.getParentId(), dto.getParentId())){
            //查询新的parent菜单
            Menu parent=getOne(new LambdaQueryWrapper<Menu>().select(Menu::getParentId,Menu::getType).eq(Menu::getId,dto.getParentId()).last("limit 1"));
            verifyForm(menu,parent);
        }
        if(!updateById(menu)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public void remove(Long menuId) {
        Menu menu=getById(menuId);
        if(menu==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        //存储所有要删除的id
        List<Long> idList = new ArrayList<>();
        //获得所有需要删除的id
        selectChildListById(menuId, idList,false);
        //添加删除的节点id
        idList.add(menuId);
        Menu updateMenu=new Menu();
        updateMenu.setIsDeleted(DeletedEnum.YES.getValue());
        baseMapper.update(updateMenu,new LambdaQueryWrapper<Menu>().in(Menu::getId,idList));
    }

    /**
     * 递归通过跟节点id获取所有子节点数据
     * @param rootId 跟节点id
     * @param idList 子节点id集合
     * @param excludeBtn 是否忽略按钮
     */
    private void selectChildListById(Long rootId, List<Long> idList,boolean excludeBtn) {
        //查询数据库pid等于id的数据
        List<Menu> childList = baseMapper.selectList(new LambdaQueryWrapper<Menu>().eq(Menu::getParentId,rootId).select(Menu::getId,Menu::getType));
        //递归查询下一级id,同时将上一次查询结果添加到list集合
        childList.forEach(menu-> {
            if(!excludeBtn||!menu.getType().equals(MenuTypeEnum.btn.getValue())){
                idList.add(menu.getId());
                selectChildListById(menu.getId(), idList,excludeBtn);
            }

        });
    }


    @Override
    public List<MenuOptionVO> options(boolean includeRoot, boolean excludeBtn, Long menuId) {
        Menu root=new Menu();
        root.setId(SystemConstant.DEFAULT_ID);
        root.setName(SystemConstant.DEFAULT_NAME);
        List<Menu> result;
        List<Long> ids=new ArrayList<>();
        if(menuId!=null){
            selectChildListById(menuId,ids,excludeBtn);
        }
        result=list(new LambdaQueryWrapper<Menu>().select(Menu::getId,Menu::getParentId,Menu::getName).notIn(!ids.isEmpty(),Menu::getId,ids).ne(excludeBtn,Menu::getType,MenuTypeEnum.btn.getValue()).eq(Menu::getIsDeleted,DeletedEnum.NO.getValue()).orderByDesc(Menu::getSort));
        if(includeRoot){
            result.add(root);
        }
        return TreeUtil.buildTree(MenuConverter.instance.menuToMenuOptionVO(result));
    }
}

