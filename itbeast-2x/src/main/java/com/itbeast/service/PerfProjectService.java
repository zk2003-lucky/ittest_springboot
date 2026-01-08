package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.PerfProject;
import com.itbeast.web.admin.model.dto.PagePerfProjectDTO;
import com.itbeast.web.admin.model.dto.PerfProjectDTO;
import com.itbeast.web.admin.model.vo.PerfProjectDetailVO;
import com.itbeast.web.admin.model.vo.PerfProjectVO;

import java.util.List;

/**
 * 绩效项目表(PerfProject)表服务接口
 *
 * @author 李欣锐
 * @since 2025-03-03 09:57:22
 */
public interface PerfProjectService extends IService<PerfProject> {

    PageResult<PerfProjectVO> pageQuery(PagePerfProjectDTO dto);

    void save(PerfProjectDTO dto);

    void update(PerfProjectDTO dto);

    void remove(List<Long> ids);

    PerfProjectDetailVO detail(Long id);
}

