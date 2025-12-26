package com.vehicle.domains.entity;

import lombok.Data;

import java.util.Date;

@Data
public class SysRolePermissionEntity {
    /**
     * 主键Id
     */
    private Long id;
    /**
     * 权限Id
     */
    private Long permissionId;
    /**
     * 角色Id
     */
    private Long roleId;
    /**
     * 创建时间
     */
    private Date createTime;
}