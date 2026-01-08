package com.itbeast.web.admin.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.itbeast.config.validator.group.Update;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/10/14
 */
@Data
public class BookDTO {
    /**
     * id
     */
    @NotNull(groups = {Update.class},message = "id不能为空")
    private Long id;
    /**
     * 图书作者
     */
    @NotBlank(message = "作者不能为空")
    private String author;
    /**
     * 图书封面
     */
    @NotBlank(message = "封面不能为空")
    private String coverImage;
    /**
     * 图书ISBN编码
     */
    @NotBlank(message = "ISBN编码不能为空")
    private String isbn;
    /**
     * 图书名称
     */
    @NotBlank(message = "图书名称不能为空")
    private String name;
    /**
     * 图书页数
     */
    private Integer pages;
    /**
     * 价格
     */

    private BigDecimal price;
    /**
     * 出版社
     */
    @NotBlank(message = "出版社不能为空")
    private String publish;
    /**
     * 出版时间
     */
    @NotNull(message = "出版时间不能为空")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date publishTime;
    /**
     * 库存
     */

    private Integer stock;
    /**
     * 简介
     */
    private String introduction;
    /**
     * 分类ID
     */
    @NotNull(message = "分类不能为空")
    private Long categoryId;

    /**
     * 状态 （DISABLE:下架；ENABLE:上架）
     */
    private String status;

}
