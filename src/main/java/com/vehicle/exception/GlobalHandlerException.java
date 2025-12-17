package com.vehicle.exception;

import com.fasterxml.jackson.databind.exc.InvalidFormatException;
import com.vehicle.domains.vo.Result;
import com.vehicle.enums.StatusCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;
import java.util.Date;
import java.util.HashMap;

@Slf4j
@RestControllerAdvice
public class GlobalHandlerException{
    //================================自定义异常开始=======================================
    @ExceptionHandler(VehicleAccessException.class)
    public Result<Void> VehicleAccessExceptionHandler(VehicleAccessException e){
        log.info("出现系统异常",e);
        return Result.error(e.getDefineCode(), e.getMessage());
    }
    //================================系统异常开始=======================================
    @ExceptionHandler(Exception.class)
    public Result<Void> exceptionHandler(Exception e){
        log.info("出现系统异常",e);
        return Result.error(StatusCode.SYSTEM_ERROR.getCode(),StatusCode.SYSTEM_ERROR.getMessage());
    }
    @ExceptionHandler(NoResourceFoundException.class)
    public Result<Void> NoResourceFoundExceptionHandler(NoResourceFoundException e){
        log.info("出现系统异常",e);
        return Result.error(StatusCode.SYSTEM_ERROR.getCode(),"这里是未知之地");
    }
    //================================参数异常开始=======================================
    @ExceptionHandler(DuplicateKeyException.class)
    public Result<Void>DuplicateKeyExceptionHandler(DuplicateKeyException e){
        log.warn("唯一约束冲突：{}", e.getMessage());
        return Result.error(StatusCode.DATA_EXIST.getCode(), "角色编码或名称已存在");
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<Void> MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException e){
        HashMap<String, String> errors = new HashMap<>();
        e.getBindingResult().getAllErrors().forEach(error->{
            String field = ((FieldError) error).getField();
            String errorMessage=error.getDefaultMessage();
            errors.put(field,errorMessage);
        });
        return Result.error(StatusCode.PARAMS_ERROR.getCode(),"请求参数异常："+ errors);
    }
    /**
     * JSON 日期格式对不上等反序列化失败
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public Result<Void> handleHttpMessageNotReadable(HttpMessageNotReadableException e) {
        Throwable cause = e.getCause();
        if (cause instanceof InvalidFormatException ife &&
                Date.class.isAssignableFrom(ife.getTargetType())) {
            return Result.error(StatusCode.PARAMS_ERROR.getCode(), "日期格式错误，请使用 yyyy-MM-dd HH:mm:ss");
        }
        return Result.error(StatusCode.PARAMS_ERROR.getCode(), "参数格式错误：" + cause.getMessage());
    }
}
