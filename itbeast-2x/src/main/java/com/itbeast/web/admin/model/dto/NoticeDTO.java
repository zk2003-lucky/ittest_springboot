package com.itbeast.web.admin.model.dto;

import com.itbeast.config.validator.group.Update;
import javax.validation.constraints.NotNull;
import lombok.Data;


/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Data
public class NoticeDTO {

    @NotNull(groups = {
            Update.class
    },message = "id不能为空")
    private Long id;

    /**
     * 标题
     */
    private String title;
    /**
     * 内容
     */
    private String content;
}
