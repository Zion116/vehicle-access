package com.vehicle.domains.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;


@Data
public class QueryRoleBo {
    @Schema(name = "roleCode",description = "角色编号")
    private String roleCode;
    @Schema(name = "roleName",description = "角色名称")
    private String roleName;
    @Schema(name = "ids",description = "角色Id列表")
    private List<Long> ids;
    @Schema(name = "statusList",description = "状态列表")
    private List<String> statusList;
}
