package com.vehicle.service;

import com.vehicle.domains.bo.QueryRoleBo;
import com.vehicle.domains.entity.SysRoleEntity;

import java.util.List;

public interface SysRoleService {
    void addRole(SysRoleEntity sysRoleEntity);

    void deleteRole(Long id);

    SysRoleEntity selectRoleById(Long id);

    void updateRole(SysRoleEntity sysRoleEntity);

    List<SysRoleEntity> selectRoleList(QueryRoleBo queryRoleBo);
}
