package com.vehicle.service.impl;

import com.vehicle.domains.bo.QueryPermissionBo;
import com.vehicle.domains.entity.SysPermissionEntity;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.mapper.SysPermissionMapper;
import com.vehicle.service.SysPermissionService;
import jakarta.annotation.Resource;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysPermissionServiceImpl implements SysPermissionService {

    @Resource
    private SysPermissionMapper sysPermissionMapper;

    @Override
    public void add(SysPermissionEntity entity) {
        try {
            sysPermissionMapper.insert(entity);
        } catch (DuplicateKeyException e) {
            throw VehicleAccessException.DATA_EXIST.newInstance("权限已存在");
        }
    }

    @Override
    public void deleteById(Long id) {
        int i = sysPermissionMapper.deleteByPrimaryKey(id);
        if (i != 1) {
            throw VehicleAccessException.DATA_NOT_EXIST;
        }
    }

    @Override
    public void update(SysPermissionEntity entity) {
        SysPermissionEntity exist = sysPermissionMapper.selectByPrimaryKey(entity.getId());
        if (exist == null) {
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("权限不存在，更新失败");
        }
        sysPermissionMapper.updateByPrimaryKeySelective(entity);
    }

    @Override
    public SysPermissionEntity getById(Long id) {
        return sysPermissionMapper.selectByPrimaryKey(id);
    }

    @Override
    public List<SysPermissionEntity> selectList(QueryPermissionBo queryPermissionBo) {
        // 这里调用之前 XML 里写的动态查询
        return sysPermissionMapper.selectList(queryPermissionBo);
    }
}