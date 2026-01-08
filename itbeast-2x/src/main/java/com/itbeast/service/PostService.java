package com.itbeast.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.itbeast.common.base.PageResult;
import com.itbeast.entity.Post;
import com.itbeast.web.admin.model.dto.PagePostDTO;
import com.itbeast.web.admin.model.dto.PostDTO;
import com.itbeast.web.admin.model.vo.PostDetailVO;
import com.itbeast.web.admin.model.vo.PostVO;

import java.util.List;

/**
 * 岗位信息表(Post)表服务接口
 *
 * @author 李欣锐
 * @since 2025-03-03 14:21:28
 */
public interface PostService extends IService<Post> {

    PageResult<PostVO> pageQuery(PagePostDTO dto);

    void save(PostDTO dto);

    PostDetailVO detail(Long postId);

    void update(PostDTO dto);

    void remove(List<Long> postIds);

    List<PostVO> options(String pattern);

    String getPostName(Long id);
}

