package com.itbeast.web.admin.model.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 岗位信息表(Post)表实体类
 *
 * @author 李欣锐
 * @since 2024-04-10 22:29:40
 */
@Data

public class PostVO {
    /**
     * 岗位ID
     */
    private Long id;
    /**
     * 岗位编码
     */
    private String postCode;
    /**
     * 岗位名称
     */
    private String postName;
    /**
     * 显示顺序
     */
    private Integer postSort;
    /**
     * 部门状态（DISABLE:禁用；ENABLE:启用）
     */
    private String status;

    /**
     * 创建时间
     */
    private LocalDateTime gmtCreate;

    /**
     * 更新时间
     */
    private LocalDateTime gmtModified;

}
