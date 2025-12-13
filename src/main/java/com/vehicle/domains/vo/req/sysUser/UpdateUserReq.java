package com.vehicle.domains.vo.req.sysUser;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "更新用户请求参数")
public class UpdateUserReq {
    @Schema(name = "id",description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(name = "username",description = "用户名")
    @NotEmpty(message = "用户名不能为空")
    @Pattern(regexp = "^\\S*$", message = "用户名不能包含空格")
    private String username;

    @Schema(name = "password",description = "密码")
    @NotEmpty(message = "密码不能为空")
    @Size(min = 8, message = "密码长度不能小于8位")
    @Pattern(regexp = "^\\S*$", message = "密码不能包含空格")
    private String password;

    @Schema(name = "phone",description = "手机号")
    @NotEmpty(message = "手机号不能为空")
    @Pattern(regexp = "^\\S*$", message = "手机号不能包含空格")
    private String phone;
}
