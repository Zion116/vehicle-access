package com.vehicle.domains.bo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;


@Data
public class QueryPermissionBo {
    @Schema(name = "permissionName", description = "权限名称")
    private String permissionName;

    @Schema(name = "permissionCode", description = "权限编码")
    private String permissionCode;

    @Schema(name = "permissionType", description = "权限类型")
    private String permissionType;

    @Schema(name = "permissionIds",description = "权限id列表")
    private List<Long> Ids;

    private List<String> statusList;
}