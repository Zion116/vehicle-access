package com.vehicle.domains.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;


@Data
public class QueryRoleBo {
    @Schema(name = "roleCode",description = "角色编号")
    private String roleCode;
    @Schema(name = "roleName",description = "角色名称")
    private String roleName;
}
