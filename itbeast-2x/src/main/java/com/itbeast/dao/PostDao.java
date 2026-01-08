package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.Post;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 岗位信息表(Post)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-03-03 14:21:28
 */
public interface PostDao extends BaseMapper<Post> {
    List<Post> getUserByPostId(@Param("ids") List<Long> ids);
}

