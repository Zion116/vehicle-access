package com.vehicle.service.impl;

import com.vehicle.domains.bo.QueryRoleBo;
import com.vehicle.domains.entity.SysRoleEntity;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.mapper.SysRoleMapper;
import com.vehicle.service.SysRoleService;
import jakarta.annotation.Resource;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysRoleServiceImpl implements SysRoleService {
    @Resource
    private SysRoleMapper sysRoleMapper;
    @Override
    public void addRole(SysRoleEntity sysRoleEntity) {
        if (null==sysRoleEntity.getStatus()){
            sysRoleEntity.setStatus("ACTIVE");
        }
        try {
            sysRoleMapper.insert(sysRoleEntity);
        } catch (DuplicateKeyException e) {
            throw VehicleAccessException.DATA_EXIST.newInstance("角色已存在");
        }
    }

    @Override
    public void deleteRole(Long id) {
        SysRoleEntity sysRoleEntity=sysRoleMapper.selectById(id);
        if (sysRoleEntity!=null){
            throw VehicleAccessException.DATA_NOT_EXIST;
        }
        sysRoleMapper.deleteById(id);
    }

    @Override
    public SysRoleEntity selectRoleById(Long id) {
        return sysRoleMapper.selectById(id);
    }

    @Override
    public void updateRole(SysRoleEntity sysRoleEntity) {
        sysRoleMapper.updateById(sysRoleEntity);
    }

    @Override
    public List<SysRoleEntity> selectRoleList(QueryRoleBo queryRoleBo) {
        return sysRoleMapper.selectPage(queryRoleBo);
    }
}
