package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.converter.LogConverter;
import com.itbeast.dao.OperationLogDao;
import com.itbeast.entity.OperationLog;
import com.itbeast.service.OperationLogService;
import com.itbeast.web.admin.model.dto.PageOperationLogDTO;
import com.itbeast.web.admin.model.vo.OperationLogVO;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 操作日志记录(OperationLog)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
@Service
public class OperationLogServiceImpl extends ServiceImpl<OperationLogDao, OperationLog> implements OperationLogService {

    @Override
    public PageResult<OperationLogVO> pageQuery(PageOperationLogDTO dto) {
        IPage<OperationLog> result =getBaseMapper().selectPage(new Page<>(dto.getCurrent(),dto.getSize()),new LambdaQueryWrapper<OperationLog>()
                .like(StringUtils.hasLength(dto.getOperationName()),OperationLog::getCreateName,dto.getOperationName())
                .eq(StringUtils.hasLength(dto.getIp()),OperationLog::getIp,dto.getIp())
                .eq(StringUtils.hasLength(dto.getOperationType()),OperationLog::getOperationType,dto.getOperationType())
                .eq(dto.getStatus()!=null,OperationLog::getStatus,dto.getStatus())
                .eq(OperationLog::getIsDeleted, DeletedEnum.NO.getValue())
                .ge(StringUtils.hasLength(dto.getStartTime()),OperationLog::getGmtCreate,dto.getStartTime())
                .le(StringUtils.hasLength(dto.getEndTime()),OperationLog::getGmtCreate,dto.getEndTime())
                .orderByDesc(OperationLog::getGmtCreate)
        );

        return PageResult.getPage(LogConverter.instance.operationLogToOperationLogVO(result.getRecords()), result.getTotal());
    }

    @Override
    public void remove(List<Long> ids) {
        OperationLog operationLog=new OperationLog();
        operationLog.setIsDeleted(DeletedEnum.YES.getValue());
        if(!update(operationLog,new LambdaQueryWrapper<OperationLog>().in(OperationLog::getId,ids))){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }
}

