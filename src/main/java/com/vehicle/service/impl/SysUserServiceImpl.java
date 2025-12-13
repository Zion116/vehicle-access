package com.vehicle.service.impl;


import com.vehicle.domains.bo.QueryUserBo;
import com.vehicle.domains.entity.SysUserEntity;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.mapper.SysUserMapper;
import com.vehicle.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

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

    @Override
    public List<SysUserEntity> selectUserList(QueryUserBo queryUserBo) {
        return sysUserMapper.selectUserList(queryUserBo);
    }

    @Override
    public void updateUser(SysUserEntity sysUserEntity) {
        sysUserMapper.updateById(sysUserEntity);
    }

    @Override
    public void deleteUserById(Long id) {
        int i = sysUserMapper.deleteById(id);
        if (i!=1){
            throw VehicleAccessException.DATA_NOT_EXIST;
        }
        sysUserMapper.deleteById(id);
    }

    @Override
    public SysUserEntity getUserById(Long id) {
        return sysUserMapper.selectById(id);
    }

}
