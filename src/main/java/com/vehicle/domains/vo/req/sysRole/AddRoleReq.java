package com.vehicle.domains.vo.req.sysRole;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;


@Data
public class AddRoleReq {
    @Schema(name = "roleCode",description = "角色编码(唯一标识)")
    @NotEmpty(message = "角色编码不能为空")
    private String roleCode;
    @Schema(name = "roleName",description = "角色名称")
    @NotEmpty(message = "角色名称不能为空")
    private String roleName;
    @Schema(name = "status",description = "角色状态")
    @NotEmpty(message = "角色状态不能为空")
    private String status;
}
