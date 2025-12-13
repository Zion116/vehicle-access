package com.vehicle.domains.vo;

import com.vehicle.enums.StatusCode;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Result<T> {
    private String code;
    private String message;
    private T data;

    /**
     * 两参构造
     */
    public Result(StatusCode statusCode){
        this.code=statusCode.getCode();
        this.message=statusCode.getMessage();
    }

    /**
     * 统一封装成功且Data为空的信息
     */
    public static Result<Void> success(){
        return new Result<>(StatusCode.SUCCESS);
    }
    /**
     * 统一封装成功且Data不为空的消息
     */
    public static <T>Result<T> success(T data){
        Result<T> Result = new Result<>(StatusCode.SUCCESS);
        Result.setData(data);
        return Result;
    }
    /**
     * 统一封装失败的消息
     */
    public static Result<Void> error(String code, String message){
        Result<Void> Result = new Result<>();
        Result.setCode(code);
        Result.setMessage(message);
        return Result;
    }

}
