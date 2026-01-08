package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.OperationLog;
import com.itbeast.web.admin.model.dto.PageOperationLogDTO;
import com.itbeast.web.admin.model.vo.OperationLogVO;

import java.util.List;

/**
 * 操作日志记录(OperationLog)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
public interface OperationLogService extends IService<OperationLog> {

    PageResult<OperationLogVO> pageQuery(PageOperationLogDTO dto);

    void remove(List<Long> ids);
}

