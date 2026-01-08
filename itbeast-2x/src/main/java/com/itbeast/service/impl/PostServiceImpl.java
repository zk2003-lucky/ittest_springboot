package com.itbeast.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.common.base.PageResult;
import com.itbeast.common.base.ResponseCode;
import com.itbeast.common.enums.DeletedEnum;
import com.itbeast.common.exception.BizException;
import com.itbeast.converter.PostConverter;
import com.itbeast.dao.PostDao;
import com.itbeast.entity.Post;
import com.itbeast.service.PostService;
import com.itbeast.web.admin.model.dto.PagePostDTO;
import com.itbeast.web.admin.model.dto.PostDTO;
import com.itbeast.web.admin.model.vo.PostDetailVO;
import com.itbeast.web.admin.model.vo.PostVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.text.MessageFormat;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 岗位信息表(Post)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-03-03 14:21:28
 */
@Service
public class PostServiceImpl extends ServiceImpl<PostDao, Post> implements PostService {

    @Override
    public PageResult<PostVO> pageQuery(PagePostDTO dto) {
        IPage<Post> postIPage = getBaseMapper().selectPage(new Page<>(dto.getCurrent(), dto.getSize()),
                new LambdaQueryWrapper<Post>()
                        .select(Post::getId, Post::getPostCode, Post::getPostName, Post::getPostSort, Post::getGmtCreate, Post::getStatus, Post::getGmtModified)
                        .like(StringUtils.hasLength(dto.getPostCode()), Post::getPostCode, dto.getPostCode())
                        .like(StringUtils.hasLength(dto.getPostName()), Post::getPostName, dto.getPostName())
                        .eq(dto.getStatus() != null, Post::getStatus, dto.getStatus())
                        .eq(Post::getIsDeleted, DeletedEnum.NO.getValue()));

        return PageResult.getPage(PostConverter.instance.toListPostVO(postIPage.getRecords()), postIPage.getTotal());
    }
    private void checkPostCodeUnique(PostDTO dto) {
        if (getOne(new LambdaQueryWrapper<Post>().select(Post::getId).ne(dto.getId()!=null,Post::getId,dto.getId()).eq(Post::getPostCode, dto.getPostCode()).eq(Post::getIsDeleted, DeletedEnum.NO.getValue()).last("limit 1")) != null) {
            throw new BizException(ResponseCode.POST_CODE_EXISTS_ERROR);
        }
    }

    private void checkPostNameUnique(PostDTO dto) {
        if (getOne(new LambdaQueryWrapper<Post>().select(Post::getId).eq(Post::getPostName, dto.getPostName()).ne(dto.getId()!=null,Post::getId,dto.getId()).eq(Post::getIsDeleted, DeletedEnum.NO.getValue()).last("limit 1")) != null) {
            throw new BizException(ResponseCode.POST_CODE_EXISTS_ERROR);
        }
    }

    @Override
    public void save(PostDTO dto) {
        checkPostNameUnique(dto);
        checkPostCodeUnique(dto);
        Post insert = PostConverter.instance.toPost(dto);
        if (!save(insert)) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public PostDetailVO detail(Long postId) {
        return PostConverter.instance.toPostDetail(getById(postId));
    }

    @Override
    public void update(PostDTO dto) {
        checkPostNameUnique(dto);
        checkPostCodeUnique(dto);
        Post update = PostConverter.instance.toPost(dto);
        if (!updateById(update)) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void remove(List<Long> postIds) {
        if (postIds == null || postIds.isEmpty()) {
            throw new BizException(ResponseCode.DATA_PARAM_ERROR);
        }
        List<Post> list = getBaseMapper().getUserByPostId(postIds);
        if (list != null && !list.isEmpty()) {
            String message = list.stream().map(Post::getPostName).collect(Collectors.joining(","));
            throw new BizException(ResponseCode.POST_HAS_USER_ERROR.getCode(), MessageFormat.format("职位:[{0}]{1}", message, ResponseCode.POST_HAS_USER_ERROR.getMessage()));
        }
        //一系列条件判断通过后可以删除岗位
        Post post = new Post();
        post.setIsDeleted(DeletedEnum.YES.getValue());
        if (!update(post, new LambdaQueryWrapper<Post>().in(Post::getId, postIds))) {
            throw new BizException(ResponseCode.OPERATION_ERROR);
        }
    }

    @Override
    public List<PostVO> options(String pattern) {
        List<Post> list = list(new LambdaQueryWrapper<Post>().select(Post::getId, Post::getPostName).like(StringUtils.hasLength(pattern), Post::getPostName, pattern).eq(Post::getIsDeleted, DeletedEnum.NO.getValue()).last("limit 100"));
        return PostConverter.instance.toListPostVO(list);
    }

    @Override
    public String getPostName(Long id) {
        Post user = getById(id);
        return user==null?null:user.getPostName();
    }
}

