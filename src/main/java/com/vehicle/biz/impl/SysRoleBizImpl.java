package com.vehicle.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.vehicle.biz.SysRoleBiz;
import com.vehicle.domains.bo.QueryPermissionBo;
import com.vehicle.domains.bo.QueryRoleBo;
import com.vehicle.domains.entity.SysPermissionEntity;
import com.vehicle.domains.entity.SysRoleEntity;
import com.vehicle.domains.entity.SysRolePermissionEntity;
import com.vehicle.domains.entity.SysUserRoleEntity;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysPermission.AddRolePermissionReq;
import com.vehicle.domains.vo.req.sysRole.AddRoleReq;
import com.vehicle.domains.vo.req.sysRole.RoleListReq;
import com.vehicle.domains.vo.req.sysRole.UpdateRoleReq;
import com.vehicle.domains.vo.res.SysRoleRes;
import com.vehicle.enums.ActiveEnum;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.service.SysPermissionService;
import com.vehicle.service.SysRolePermissionService;
import com.vehicle.service.SysRoleService;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class SysRoleBizImpl implements SysRoleBiz {
    @Resource
    private SysRoleService sysRoleService;

    @Resource
    private SysPermissionService sysPermissionService;
    @Resource
    private SysRolePermissionService sysRolePermissionService;

    @Override
    public void deleteRole(Long id) {
        sysRoleService.deleteRole(id);
    }

    @Override
    public void addRole(AddRoleReq addRoleReq) {
        SysRoleEntity sysRoleEntity = new SysRoleEntity();
        BeanUtil.copyProperties(addRoleReq,sysRoleEntity);
        sysRoleService.addRole(sysRoleEntity);
    }

    @Override
    public void updateRole(UpdateRoleReq req) {
        checkRoleExist(req.getId());
        SysRoleEntity newSysRoleEntity = new SysRoleEntity();
        BeanUtil.copyProperties(req,newSysRoleEntity);
        sysRoleService.updateRole(newSysRoleEntity);
    }

    @Override
    public SysRoleRes selectRoleById(Long id) {
        SysRoleEntity sysRoleEntity = sysRoleService.selectRoleById(id);
        SysRoleRes sysRoleRes = new SysRoleRes();
        BeanUtil.copyProperties(sysRoleEntity,sysRoleRes);
        return sysRoleRes;
    }

    @Override
    public BasePage<SysRoleRes> list(RoleListReq req) {
        Page<SysRoleEntity> pages= PageHelper.startPage(req.getPageNo(), req.getPageSize());

        QueryRoleBo queryRoleBo = new QueryRoleBo();
        BeanUtil.copyProperties(req,queryRoleBo);

        List<SysRoleEntity> sysRoleEntityList= sysRoleService.selectRoleList(queryRoleBo);
        List<SysRoleRes> list=sysRoleEntityList.stream()
                .map(sysRoleEntity -> {
                    SysRoleRes sysRoleRes = new SysRoleRes();
                    BeanUtil.copyProperties(sysRoleEntity,sysRoleRes);
                    return sysRoleRes;
                }).toList();
        return BasePage.generateResult(pages.getPages(), pages.getTotal(),list);
    }

    @Override
    public void addRolePermissions(AddRolePermissionReq req) {
        // 1. 校验角色是否存在
        checkRoleExist(req.getRoleId());
        // 2. 权限是否为空 为空删除所有权限
        if(CollectionUtil.isEmpty(req.getPermissionIds())){
            sysRolePermissionService.addRolePermissions(req.getRoleId(),null);
            return;
        }
        // 3. 判断权限是否合法
        QueryPermissionBo queryPermissionBo = new QueryPermissionBo();
        queryPermissionBo.setIds(req.getPermissionIds());
        queryPermissionBo.setStatusList(Collections.singletonList(ActiveEnum.ACTIVE.name()));
        List<SysPermissionEntity> sysPermissionEntityList = sysPermissionService.selectList(queryPermissionBo);
        if (CollectionUtil.isEmpty(sysPermissionEntityList)
                ||req.getPermissionIds().size()!=sysPermissionEntityList.size()){
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("有权限id不存在");
        }
        // 4. 删除老的权限添加新的权限
        List<SysRolePermissionEntity> list = new ArrayList<>();
        for (Long permissionId: req.getPermissionIds()){
            SysRolePermissionEntity sysRolePermissionEntity = new SysRolePermissionEntity();
            sysRolePermissionEntity.setRoleId(req.getRoleId());
            sysRolePermissionEntity.setPermissionId(permissionId);
            list.add(sysRolePermissionEntity);
        }
        sysRolePermissionService.addRolePermissions(req.getRoleId(),list);
    }
    private void checkRoleExist(Long id){
        SysRoleEntity sysRoleEntity = sysRoleService.selectRoleById(id);
        if (null==sysRoleEntity){
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("角色不存在");
        }
    }
}
