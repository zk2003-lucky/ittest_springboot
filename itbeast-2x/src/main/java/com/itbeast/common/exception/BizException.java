package com.itbeast.common.exception;

import com.itbeast.common.base.ResponseCode;
import lombok.Getter;

/**
 * @author: 李欣锐
 * @description:
 * @date: 2024/7/8
 */
@Getter
public class BizException extends RuntimeException{
    private final int code;
    private final String message;

    public BizException(int code, String message) {
        super(message);
        this.code = code;
        this.message = message;
    }

    public BizException(ResponseCode responseCode){
        super((responseCode.getMessage()));
        this.code=responseCode.getCode();
        this.message=responseCode.getMessage();
    }
}
