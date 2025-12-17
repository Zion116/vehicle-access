package com.vehicle.domains.vo.req.sysRole;


import com.vehicle.domains.vo.BasePageReq;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoleListReq extends BasePageReq {
    @Schema(name = "roleCode",description = "角色编号")
    private String roleCode;
    @Schema(name = "roleName",description = "角色名称")
    private String roleName;

}
