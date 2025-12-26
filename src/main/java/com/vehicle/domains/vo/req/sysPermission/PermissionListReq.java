package com.vehicle.domains.vo.req.sysPermission;

import com.vehicle.domains.vo.BasePageReq;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "查询权限列表请求对象")
public class PermissionListReq extends BasePageReq {
    @Schema(description = "权限名称 (模糊搜索)")
    private String permissionName;

    @Schema(description = "权限类型")
    private String permissionType;

    @Schema(description = "父权限ID")
    private Long parentId;

    @Schema(description = "状态")
    private String status;
}