package com.vehicle.domains.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class BasePageReq {
    @Schema(name="pageNo", description = "页面编号默认从1开始")
    private Integer pageNo=1;

    @Schema(name="pageSize", description = "页面条数默认10条")
    private Integer pageSize=10;
}
