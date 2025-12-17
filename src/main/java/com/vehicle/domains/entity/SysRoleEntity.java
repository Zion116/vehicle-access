package com.vehicle.domains.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class SysRoleEntity {
    private Long id;
    private String roleCode;
    private String roleName;
    private String status;
    private Date createTime;
    private Date update_time;
}
