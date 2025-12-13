package com.vehicle.domains.vo.req.sysUser;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Schema(description = "查询用户列表参数")
@Data
public class GetUserPageReq {
    @Schema(description = "从第几页开始查询")
    private int pageNum;
    @Schema(description = "页面大小")
    private Integer pageSize;
    @Schema(name = "startTime",description = "开始时间")
    private Date startTime;
    @Schema(name = "endTime",description = "结束时间")
    private Date endTime;
}
