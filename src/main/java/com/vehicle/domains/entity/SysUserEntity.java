package com.vehicle.domains.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SysUserEntity {
    private Long id;
    private String username;
    private String password;
    private String phone;
    private Date createTime;
}
