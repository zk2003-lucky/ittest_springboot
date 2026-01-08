package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.cache.RedisCache;
import com.itbeast.config.cache.RedisKeys;
import com.itbeast.config.secure.CurrentAdminUser;
import com.itbeast.converter.DictTypeConverter;
import com.itbeast.dao.DictTypeDao;
import com.itbeast.entity.DictData;
import com.itbeast.entity.DictType;
import com.itbeast.service.DictDataService;
import com.itbeast.service.DictTypeService;
import com.itbeast.web.admin.model.dto.DictTypeDTO;
import com.itbeast.web.admin.model.dto.PageDictTypeDTO;
import com.itbeast.web.admin.model.vo.DictTypeDetailVO;
import com.itbeast.web.admin.model.vo.DictTypeVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

/**
 * 字典类型表(DictType)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Service
public class DictTypeServiceImpl extends ServiceImpl<DictTypeDao, DictType> implements DictTypeService {
    @Resource
    private RedisCache redisCache;
    @Resource
    private DictDataService dictDataService;

    @Resource
    private CurrentAdminUser currentAdminUser;

    @Override
    public PageResult<DictTypeVO> pageQuery(PageDictTypeDTO dto) {
        IPage<DictType> result=  getBaseMapper().selectPage(new Page<>(dto.getCurrent(),dto.getSize()),
                new LambdaQueryWrapper<DictType>()
                        .select(DictType::getId, DictType::getDictName, DictType::getDictCode, DictType::getStatus, DictType::getRemark, DictType::getGmtCreate, DictType::getGmtModified)
                        .like(StringUtils.hasLength(dto.getDictName()), DictType::getDictName,dto.getDictName())
                        .like(StringUtils.hasLength(dto.getDictCode()), DictType::getDictCode,dto.getDictCode())
                        .eq(dto.getStatus()!=null, DictType::getStatus, dto.getStatus())
                        .ge(dto.getStartTime()!=null ,DictType::getGmtCreate,dto.getStartTime())
                        .le(dto.getEndTime()!=null ,DictType::getGmtCreate,dto.getEndTime())
                        .eq(DictType::getIsDeleted, DeletedEnum.NO.getValue()));


        return PageResult.getPage(DictTypeConverter.instance.dictTypeToDictTypeVo(result.getRecords()), result.getTotal());
    }

    @Override
    public void save(DictTypeDTO dto) {
        if(getOne(new LambdaQueryWrapper<DictType>().select(DictType::getId).eq(DictType::getDictCode,dto.getDictCode()).eq(DictType::getIsDeleted,DeletedEnum.NO.getValue()).last("limit 1"))!=null){
            throw new BizException(ResponseCode.DICT_CODE_EXISTS_ERROR);
        }
        DictType dictType=DictTypeConverter.instance.dictTypeDtoToDictType(dto);
        dictType.setUpdater(currentAdminUser.getUserId());
        if(!save(dictType)){
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
        redisCache.delete(RedisKeys.getDictTypeAllKey());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void update(DictTypeDTO dto) {
        DictType type = getById(dto.getId());
        if(type==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        if(exists(new LambdaQueryWrapper<DictType>().select(DictType::getId).eq(DictType::getDictCode,dto.getDictCode()).eq(DictType::getIsDeleted,DeletedEnum.NO.getValue()).ne(DictType::getId,dto.getId()).last("limit 1"))){
            throw new BizException(ResponseCode.DICT_CODE_EXISTS_ERROR);
        }

        DictType dictType=DictTypeConverter.instance.dictTypeDtoToDictType(dto);
        dictType.setUpdater(currentAdminUser.getUserId());
        if(!updateById(dictType)){
            throw new BizException(ResponseCode.SYSTEM_ERROR);
        }
        /**
         * 编码发生变化
         */
        if(!Objects.equals(type.getDictCode(),dto.getDictCode())){
            DictData dictData=new DictData();
            dictData.setDictCode(dto.getDictCode());
            dictData.setUpdater(currentAdminUser.getUserId());
            dictDataService.
                    update(dictData,new LambdaQueryWrapper<DictData>().eq(DictData::getDictCode,type.getDictCode()));

        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void remove(List<String> dictCodes) {
        if(dictCodes==null||dictCodes.isEmpty()){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        DictType dictType=new DictType();
        dictType.setIsDeleted(DeletedEnum.YES.getValue());
        dictType.setUpdater(currentAdminUser.getUserId());
        if(!update(dictType,new LambdaQueryWrapper<DictType>().in(DictType::getDictCode,dictCodes))){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
        //删除字典常量值
        dictDataService.remove(new LambdaQueryWrapper<DictData>().in(DictData::getDictCode, dictCodes));
    }

    @Override
    public DictTypeDetailVO detail(Long id) {
        DictType dictType=getById(id);
        if(dictType==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        return DictTypeConverter.instance.dictTypeToDictTypeDetailVo(dictType);
    }

    @Override
    public void refreshDictCache() {
        redisCache.delete(RedisKeys.getDictTypeAllKey());
    }
}

