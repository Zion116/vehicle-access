package com.vehicle.controller;

import com.vehicle.biz.SysUserBiz;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.Result;
import com.vehicle.domains.vo.req.sysUser.AddUserReq;
import com.vehicle.domains.vo.req.sysUser.AddUserRoleReq;
import com.vehicle.domains.vo.req.sysUser.UpdateUserReq;
import com.vehicle.domains.vo.req.sysUser.UserListReq;
import com.vehicle.domains.vo.res.SysUserRes;
import com.vehicle.enums.StatusCode;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@Slf4j
@Tag(name ="SysUserController",description = "用户管理相关接口")
public class SysUserController {
    @Resource
    private SysUserBiz sysUserBiz;
    @PostMapping("/addUser")
    @Operation(description = "添加用户")
    public Result<Void> add(@RequestBody @Valid AddUserReq req){
        sysUserBiz.addUser(req);
        return new Result<>(StatusCode.SUCCESS);
    }
    @PostMapping("/deleteUser")
    @Operation(description = "删除用户")
    public Result<Void> delete(@RequestParam Long id){
        sysUserBiz.deleteUser(id);
        return new Result<>(StatusCode.SUCCESS);
    }

    @PostMapping("/updateUser")
    @Operation(description = "更新用户")
    public Result<Void> update(@RequestBody @Valid UpdateUserReq updateUserReq){
        sysUserBiz.updateUser(updateUserReq);
        return new Result<>(StatusCode.SUCCESS);
    }

    @GetMapping("/getUserById")
    @Operation(description = "根据ID查找用户")
    public Result<SysUserRes> get(@RequestParam Long id){
        SysUserRes sysUserRes=sysUserBiz.getById(id);
        return Result.success(sysUserRes);
    }

    @PostMapping("/list")
    @Operation(description = "查找用户页面")
    public Result<BasePage<SysUserRes>> getPage(@RequestBody @Valid UserListReq userListReq){
        return Result.success(sysUserBiz.list(userListReq));
    }
    @PostMapping("/addUserRole")
    @Operation(description = "添加用户角色")
    public Result<Void> addUserRole(@RequestBody @Valid AddUserRoleReq req){
        sysUserBiz.addUserRole(req);
        return Result.success();
    }
}
