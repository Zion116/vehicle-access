package com.vehicle.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.vehicle.biz.SysRoleBiz;
import com.vehicle.domains.bo.QueryRoleBo;
import com.vehicle.domains.entity.SysRoleEntity;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysRole.AddRoleReq;
import com.vehicle.domains.vo.req.sysRole.RoleListReq;
import com.vehicle.domains.vo.req.sysRole.UpdateRoleReq;
import com.vehicle.domains.vo.res.SysRoleRes;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.service.SysRoleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysRoleBizImpl implements SysRoleBiz {
    @Resource
    private SysRoleService sysRoleService;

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
        SysRoleEntity sysRoleEntity= sysRoleService.selectRoleById(req.getId());
        if (null==sysRoleEntity){
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("角色不存在");
        }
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
}
