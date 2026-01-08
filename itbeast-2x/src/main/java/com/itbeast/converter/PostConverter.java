package com.itbeast.converter;


import com.itbeast.entity.Post;
import com.itbeast.web.admin.model.dto.PostDTO;
import com.itbeast.web.admin.model.vo.PostDetailVO;
import com.itbeast.web.admin.model.vo.PostVO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;


/**
 * @author 李欣锐
 * @date 2023/5/12 10:41
 * @description: 用户模块对象转换器
 */
@Mapper
public interface PostConverter {
    PostConverter instance= Mappers.getMapper(PostConverter.class);



    Post toPost(PostDTO dto);
    PostDetailVO toPostDetail(Post post);

    List<PostVO> toListPostVO(List<Post> list);


}
