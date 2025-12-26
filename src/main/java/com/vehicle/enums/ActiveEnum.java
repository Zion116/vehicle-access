package com.vehicle.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ActiveEnum {
    ACTIVE("生效"),
    INACTIVE("失效");

    private final String desc;
}
