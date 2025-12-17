package com.vehicle.controller;

import com.vehicle.biz.SysRoleBiz;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.Result;
import com.vehicle.domains.vo.req.sysRole.AddRoleReq;
import com.vehicle.domains.vo.req.sysRole.RoleListReq;
import com.vehicle.domains.vo.req.sysRole.UpdateRoleReq;
import com.vehicle.domains.vo.res.SysRoleRes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/role")
@Slf4j
@Tag(name = "SysRoleController",description = "角色管理相关接口")
public class SysRoleController {
    @Resource
    private SysRoleBiz sysRoleBiz;

    @PostMapping("/add")
    @Operation(description = "添加角色")
    public Result<Void> addRole(@RequestBody @Valid AddRoleReq addRoleReq){
        sysRoleBiz.addRole(addRoleReq);
        return Result.success();
    }
    @PostMapping("/delete")
    @Operation(description = "删除角色")
    public Result<Void> deleteRole(@RequestParam Long id){
        sysRoleBiz.deleteRole(id);
        return Result.success();
    }
    @PostMapping("/update")
    @Operation(description = "更新角色")
    public Result<Void> updateRole(@RequestBody @Valid UpdateRoleReq req){
        sysRoleBiz.updateRole(req);
        return Result.success();
    }
    @PostMapping("/select")
    @Operation(description = "根据ID查询角色")
    public Result<SysRoleRes> selectRole(@RequestParam Long id){
        return Result.success(sysRoleBiz.selectRoleById(id));
    }
    @PostMapping("/list")
    @Operation(description = "查询角色页面")
    public Result<BasePage<SysRoleRes>> getPage(@RequestBody @Valid RoleListReq req){
        return Result.success(sysRoleBiz.list(req));
    }
}
