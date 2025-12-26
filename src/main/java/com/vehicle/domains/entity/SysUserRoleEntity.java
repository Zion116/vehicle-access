package com.vehicle.domains.entity;

import lombok.Data;

import java.util.Date;

@Data
public class SysUserRoleEntity {
    private Long id;
    private Long userId;
    private Long roleId;
    private Date createTime;
}
