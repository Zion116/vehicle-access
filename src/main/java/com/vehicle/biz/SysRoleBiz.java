package com.vehicle.biz;

import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysPermission.AddRolePermissionReq;
import com.vehicle.domains.vo.req.sysRole.AddRoleReq;
import com.vehicle.domains.vo.req.sysRole.RoleListReq;
import com.vehicle.domains.vo.req.sysRole.UpdateRoleReq;
import com.vehicle.domains.vo.res.SysRoleRes;

public interface SysRoleBiz {
    void addRole(AddRoleReq addRoleReq);

    void deleteRole(Long id);

    void updateRole(UpdateRoleReq req);

    SysRoleRes selectRoleById(Long id);

    BasePage<SysRoleRes> list( RoleListReq req);

    void addRolePermissions(AddRolePermissionReq req);
}
