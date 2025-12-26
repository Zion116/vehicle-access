package com.vehicle.service;


import com.vehicle.domains.entity.SysRolePermissionEntity;

import java.util.List;

public interface SysRolePermissionService {
    void addRolePermissions(Long roleId, List<SysRolePermissionEntity> list);
}
