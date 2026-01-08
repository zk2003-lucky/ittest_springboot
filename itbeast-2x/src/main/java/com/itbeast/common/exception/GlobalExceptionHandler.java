package com.itbeast.common.exception;

import com.itbeast.common.base.DataResult;
import com.itbeast.common.base.ResponseCode;
import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

/**
 * @author: 李欣锐
 * @description: 全局系统异常处理
 * @date: 2024/11/16
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception.class)
    public <T> DataResult<T> exceptionHandler(Exception exception){
        log.error("RestExceptionHandler ---- exceptionHandler:{}",exception.getMessage(),exception);
        return DataResult.fail(ResponseCode.SYSTEM_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public <T> DataResult<T> methodArgumentNotValidException(MethodArgumentNotValidException exception){
        log.error("methodArgumentNotValidException:{}",exception.getMessage(),exception);
        return DataResult.fail(ResponseCode.DATA_PARAM_ERROR.getCode(), exception.getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).collect(Collectors.joining(",")));
    }

    /**
     * 接口方法入参校验异常监控
     * @param exception
     * @return
     * @param <T>
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public <T> DataResult<T> constraintViolationException(ConstraintViolationException exception){
        log.error("constraintViolationException:{}",exception.getMessage(),exception);
        return DataResult.fail(ResponseCode.DATA_PARAM_ERROR.getCode(), exception.getConstraintViolations().stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(",")));
    }

    @ExceptionHandler(BizException.class)
    public <T> DataResult<T> bizException(BizException exception){
        log.error("bizException:{}",exception.getMessage(),exception);
        return DataResult.fail(exception.getCode(), exception.getMessage());
    }
}
