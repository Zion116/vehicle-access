package com.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum StatusCode {
    SUCCESS("000000","成功"),

    DATA_EXIST("100001","数据已存在"),
    PARAMS_ERROR("100002","参数异常" ),
    SYSTEM_ERROR("999999","系统异常"),
    DATA_NOT_EXIST("100003", "用户不存在");

    private final String code;
    private final String message;
}
