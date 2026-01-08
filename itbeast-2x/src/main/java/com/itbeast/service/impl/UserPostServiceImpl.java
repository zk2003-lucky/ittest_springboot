package com.itbeast.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.itbeast.dao.UserPostDao;
import com.itbeast.entity.UserPost;
import com.itbeast.service.UserPostService;
import org.springframework.stereotype.Service;

/**
 * 用户与岗位关联表(UserPost)表服务实现类
 *
 * @author 李欣锐
 * @since 2025-03-03 14:39:37
 */
@Service
public class UserPostServiceImpl extends ServiceImpl<UserPostDao, UserPost> implements UserPostService {

}

