package com.vehicle.domains.vo.req.sysUser;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
@Schema(description = "添加用户角色请求")
public class AddUserRoleReq {
    @Schema(name = "userId",description = "用户ID")
    @NotNull(message = "用户名ID不能为空")
    private Long userId;
    @Schema(name = "roleId",description = "角色ID列表")
    @NotNull(message = "角色ID列表不能为空")
    private List<Long> roleIds;
}
