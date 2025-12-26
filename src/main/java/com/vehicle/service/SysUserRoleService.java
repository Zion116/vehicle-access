package com.vehicle.service;

import com.vehicle.domains.entity.SysUserRoleEntity;

import java.util.List;

public interface SysUserRoleService {
    void addUserRoles(Long userId, List<SysUserRoleEntity> list);
}
