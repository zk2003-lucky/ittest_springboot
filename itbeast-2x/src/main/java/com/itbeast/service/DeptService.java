package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.entity.Dept;
import com.itbeast.web.admin.model.dto.DeptDTO;
import com.itbeast.web.admin.model.dto.DeptQueryDTO;
import com.itbeast.web.admin.model.vo.DeptDetailVO;
import com.itbeast.web.admin.model.vo.DeptOptionVO;
import com.itbeast.web.admin.model.vo.DeptVO;

import java.util.List;

/**
 * 部门表(Dept)表服务接口
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:54
 */
public interface DeptService extends IService<Dept> {

    List<DeptVO> listData(DeptQueryDTO dto);

    void save(DeptDTO dto);

    DeptDetailVO detail(Long deptId);

    void update(DeptDTO dto);

    void remove(Long deptId);

    List<DeptOptionVO> options(Long id, boolean includeRoot);

    void selectChildListById(Long rootId, List<Long> idList);
}

