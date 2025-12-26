package com.vehicle.domains.vo.req.sysPermission;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "新增权限请求对象")
public class AddPermissionReq {

    @Schema(description = "权限名称")
    @NotBlank(message = "权限名称不能为空")
    private String permissionName;

    @Schema(description = "权限编码 (如 sys:user:list)")
    @NotBlank(message = "权限编码不能为空")
    private String permissionCode;

    @Schema(description = "权限类型 (M目录 C菜单 F按钮)")
    @NotBlank(message = "权限类型不能为空")
    private String permissionType;

    @Schema(name = "parentId",description = "父级权限(0表示顶级权限)")
    @NotNull(message = "父权限不能为空")
    private Long parentId;
}