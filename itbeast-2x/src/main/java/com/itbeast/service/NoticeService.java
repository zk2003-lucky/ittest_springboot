package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.Notice;
import com.itbeast.web.admin.model.dto.NoticeDTO;
import com.itbeast.web.admin.model.dto.PageNoticeDTO;
import com.itbeast.web.admin.model.vo.NoticeDetailVO;
import com.itbeast.web.admin.model.vo.NoticeVO;

import java.util.List;

/**
 * 公告信息表(Notice)表服务接口
 *
 * @author 李欣锐
 * @since 2025-02-13 13:37:50
 */
public interface NoticeService extends IService<Notice> {

    PageResult<NoticeVO> pageQuery(PageNoticeDTO dto);

    void save(NoticeDTO dto);

    NoticeDetailVO detail(Long noticeId);

    void update(NoticeDTO dto);

    void remove(List<Long> ids);
}

