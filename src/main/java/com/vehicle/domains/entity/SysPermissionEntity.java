package com.vehicle.domains.entity;

import lombok.Data;

import java.util.Date;

@Data
public class SysPermissionEntity {
    private Long id;
    private String permissionName;
    private String permissionCode;
    private String permissionType;
    private Long parentId;
    private String status;
    private Integer orderNum;
    private Date createTime;
    private Date updateTime;
}
