package com.itbeast.common.enums;

import com.itbeast.common.base.BaseEnums;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @ClassName OSSDistrictEnum
 * @Description: 上传图片资源分区目录
 * @Author fengwensheng
 * @Date 2023/12/23
 * @Version V1.0
 **/
@Getter
@AllArgsConstructor
public enum OssDistrictEnum implements BaseEnums<String> {


    /**
     *
     */
    USER("avatar","用户模块");

    private final String value;
    private final String desc;


}
