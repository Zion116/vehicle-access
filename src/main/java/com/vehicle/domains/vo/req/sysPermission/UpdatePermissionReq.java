package com.vehicle.domains.vo.req.sysPermission;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "修改权限请求对象")
public class UpdatePermissionReq {

    @Schema(description = "权限ID")
    @NotNull(message = "ID不能为空")
    private Long id;

    @Schema(description = "权限名称")
    private String permissionName;

    @Schema(description = "权限编码")
    private String permissionCode;

    @Schema(description = "权限类型")
    private String permissionType;

    @Schema(description = "父权限ID")
    private Long parentId;

    @Schema(description = "显示顺序")
    private Integer orderNum;

    @Schema(description = "状态 (0正常 1停用)")
    private String status;
}