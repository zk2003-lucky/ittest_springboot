package com.itbeast.converter;

import com.itbeast.entity.Notice;
import com.itbeast.web.admin.model.dto.NoticeDTO;
import com.itbeast.web.admin.model.vo.NoticeDetailVO;
import com.itbeast.web.admin.model.vo.NoticeVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Mapper
public interface NoticeConverter {

    NoticeConverter instance= Mappers.getMapper(NoticeConverter.class);

    List<NoticeVO> noticeToNoticeVO(List<Notice> list);

    Notice noticeDtoToNotice(NoticeDTO dto);

    NoticeDetailVO noticeToNoticeDetailVO(Notice notice);



}
