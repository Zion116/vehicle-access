package com.vehicle.domains.vo.req.sysRole;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateRoleReq {
    @Schema(name = "id",description = "角色ID")
    @NotNull(message = "角色ID不能为空")
    private Long id;
    @Schema(name = "roleCode",description = "角色编码(唯一标识)")
    @NotNull(message = "角色编码不能为空")
    private String roleCode;
    @Schema(name = "roleName",description = "角色名称")
    @NotNull(message = "角色名称不能为空")
    private String roleName;
    @Schema(name = "status",description = "角色状态")
    @NotNull(message = "角色状态不能为空")
    private String status;
}
