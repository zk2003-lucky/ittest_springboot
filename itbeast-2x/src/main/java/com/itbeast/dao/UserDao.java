package com.itbeast.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itbeast.entity.User;
import com.itbeast.web.admin.model.dto.PageUserDTO;
import com.itbeast.web.admin.model.vo.UserVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 系统用户信息表(User)表数据库访问层
 *
 * @author 李欣锐
 * @since 2025-01-21 15:18:55
 */
public interface UserDao extends BaseMapper<User> {
    Long getPageUserTotal(@Param("dto") PageUserDTO dto);

    List<UserVO> pageUser(@Param("dto")PageUserDTO dto, @Param("offset") Integer offset, @Param("limit") Integer limit);
}

