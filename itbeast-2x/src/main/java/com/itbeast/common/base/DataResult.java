package com.itbeast.common.base;

import lombok.Data;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/8/1
 */
@Data
public class DataResult <T>{
    private int code;
    private String message;
    private T data;

    /**
     * 响应成功方法
     * 没有响应数据
     * @return
     * @param <T>
     */
    public static <T> DataResult<T> success(){
        DataResult<T> result=new DataResult<>();
        result.setCode(ResponseCode.SUCCESS.getCode());
        result.setMessage(ResponseCode.SUCCESS.getMessage());
        return result;
    }
    /**
     * 响应成功方法
     * 有响应数据
     * @return
     * @param <T>
     */
    public static <T> DataResult<T> success(T data){
        DataResult<T> result=new DataResult<>();
        result.setCode(ResponseCode.SUCCESS.getCode());
        result.setMessage(ResponseCode.SUCCESS.getMessage());
        result.setData(data);
        return result;
    }
    /**
     * 响应失败方法
     *
     * @return
     * @param <T>
     */
    public static <T> DataResult<T> fail(int code,String message){
        DataResult<T> result=new DataResult<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
    /**
     * 响应失败方法
     * 传入枚举对象
     * @return
     * @param <T>
     */
    public static <T> DataResult<T> fail(ResponseCode responseCode){
        DataResult<T> result=new DataResult<>();
        result.setCode(responseCode.getCode());
        result.setMessage(responseCode.getMessage());
        return result;
    }
}
