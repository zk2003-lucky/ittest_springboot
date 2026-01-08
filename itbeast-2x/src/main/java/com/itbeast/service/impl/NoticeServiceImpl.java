package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.config.secure.CurrentAdminUser;
import com.itbeast.converter.NoticeConverter;
import com.itbeast.dao.NoticeDao;
import com.itbeast.entity.Notice;
import com.itbeast.service.NoticeService;
import com.itbeast.web.admin.model.dto.NoticeDTO;
import com.itbeast.web.admin.model.dto.PageNoticeDTO;
import com.itbeast.web.admin.model.vo.NoticeDetailVO;
import com.itbeast.web.admin.model.vo.NoticeVO;
import javax.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * 公告信息表(Notice)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-02-13 13:37:50
 */
@Service
public class NoticeServiceImpl extends ServiceImpl<NoticeDao, Notice> implements NoticeService {

    @Resource
    private CurrentAdminUser currentAdminUser;
    @Override
    public PageResult<NoticeVO> pageQuery(PageNoticeDTO dto) {
        IPage<Notice> result =getBaseMapper().selectPage(new Page<>(dto.getCurrent(),dto.getSize()),new LambdaQueryWrapper<Notice>()
                .like(StringUtils.hasLength(dto.getTitle()),Notice::getTitle,dto.getTitle())
                .ge(StringUtils.hasLength(dto.getStartTime()),Notice::getGmtCreate,dto.getStartTime())
                .le(StringUtils.hasLength(dto.getEndTime()),Notice::getGmtCreate,dto.getEndTime())
                .eq(Notice::getIsDeleted, DeletedEnum.NO.getValue())
                .orderByDesc(Notice::getGmtCreate)
        );
        return PageResult.getPage(NoticeConverter.instance.noticeToNoticeVO(result.getRecords()), result.getTotal());
    }

    @Override
    public void save(NoticeDTO dto) {
        Notice notice = NoticeConverter.instance.noticeDtoToNotice(dto);
        notice.setCreator(currentAdminUser.getUserId());
        if(!save(notice)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public NoticeDetailVO detail(Long noticeId) {
        Notice notice = getById(noticeId);
        if(notice==null){
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        return NoticeConverter.instance.noticeToNoticeDetailVO(notice);
    }

    @Override
    public void update(NoticeDTO dto) {
        Notice notice = NoticeConverter.instance.noticeDtoToNotice(dto);
        notice.setUpdater(currentAdminUser.getUserId());
        if(!updateById(notice)){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public void remove(List<Long> ids) {
        Notice notice=new Notice();
        notice.setIsDeleted(DeletedEnum.NO.getValue());
        notice.setUpdater(currentAdminUser.getUserId());
        if(!update(notice,new LambdaQueryWrapper<Notice>().in(Notice::getId,ids))){
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }
}

