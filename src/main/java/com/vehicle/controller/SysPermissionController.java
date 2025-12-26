package com.vehicle.controller;

import com.vehicle.biz.SysPermissionBiz;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.Result;
import com.vehicle.domains.vo.req.sysPermission.AddPermissionReq;
import com.vehicle.domains.vo.req.sysPermission.PermissionListReq;
import com.vehicle.domains.vo.req.sysPermission.UpdatePermissionReq;
import com.vehicle.domains.vo.res.SysPermissionRes;
import com.vehicle.enums.StatusCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/permission")
@Tag(name = "SysPermissionController", description = "权限管理相关接口")
public class SysPermissionController {

    @Resource
    private SysPermissionBiz sysPermissionBiz;

    @PostMapping("/addPermission")
    @Operation(description = "添加权限")
    public Result<Void> addPermission(@RequestBody @Valid AddPermissionReq req) {
        sysPermissionBiz.addPermission(req);
        return new Result<>(StatusCode.SUCCESS);
    }

    @PostMapping("/deletePermission")
    @Operation(description = "删除权限")
    public Result<Void> deletePermission(
            @Parameter(schema = @Schema(name = "id",description = "权限ID"))
            @RequestParam Long id) {
        sysPermissionBiz.deletePermission(id);
        return new Result<>(StatusCode.SUCCESS);
    }

    @PostMapping("/updatePermission")
    @Operation(description = "更新权限")
    public Result<Void> updatePermission(@RequestBody @Valid UpdatePermissionReq req) {
        sysPermissionBiz.updatePermission(req);
        return new Result<>(StatusCode.SUCCESS);
    }

    @GetMapping("/getPermission")
    @Operation(description = "根据ID查找权限")
    public Result<SysPermissionRes> getPermission(@RequestParam Long id) {
        return Result.success(sysPermissionBiz.getPermissionById(id));
    }

    @PostMapping("/listPermission")
    @Operation(description = "权限列表分页查询")
    public Result<BasePage<SysPermissionRes>> getPermissionPage(@RequestBody @Valid PermissionListReq req) {
        return Result.success(sysPermissionBiz.list(req));
    }

}