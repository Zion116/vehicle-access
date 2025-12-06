package com.vehicle.service.impl;


import com.vehicle.domains.entity.SysUserEntity;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.mapper.SysUserMapper;
import com.vehicle.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.DuplicateFormatFlagsException;

@Service
public class SysUserServiceImpl implements SysUserService {
    @Resource
    private SysUserMapper sysUserMapper;
    @Override
    public void add(SysUserEntity sysUserEntity) {
        try {
            sysUserEntity.setPassword("123456");
            sysUserMapper.insert(sysUserEntity);
        } catch (DuplicateKeyException e) {
            throw VehicleAccessException.DATA_EXIST.newInstance("用户已存在");
        }
    }
}
