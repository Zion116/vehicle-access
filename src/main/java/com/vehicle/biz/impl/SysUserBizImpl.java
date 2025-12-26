package com.vehicle.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.DesensitizedUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.vehicle.biz.SysUserBiz;
import com.vehicle.domains.bo.QueryRoleBo;
import com.vehicle.domains.bo.QueryUserBo;
import com.vehicle.domains.entity.SysRoleEntity;
import com.vehicle.domains.entity.SysUserEntity;
import com.vehicle.domains.entity.SysUserRoleEntity;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysUser.AddUserReq;
import com.vehicle.domains.vo.req.sysUser.AddUserRoleReq;
import com.vehicle.domains.vo.req.sysUser.UpdateUserReq;
import com.vehicle.domains.vo.req.sysUser.UserListReq;
import com.vehicle.domains.vo.res.SysUserRes;
import com.vehicle.enums.ActiveEnum;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.mapper.SysUserRoleMapper;
import com.vehicle.service.SysRoleService;
import com.vehicle.service.SysUserRoleService;
import com.vehicle.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class SysUserBizImpl implements SysUserBiz {
    @Resource
    private SysUserService sysUserService;
    @Resource
    private SysUserRoleMapper sysUserRoleMapper;
    @Resource
    private SysRoleService sysRoleService;
    @Resource
    private SysUserRoleService sysUserRoleService;

    @Override
    public void addUser(AddUserReq req) {
        SysUserEntity sysUserEntity = new SysUserEntity();
        BeanUtil.copyProperties(req,sysUserEntity);
        sysUserService.add(sysUserEntity);
    }

    @Override
    public void deleteUser(Long id) {
        sysUserService.deleteUserById(id);
    }

    @Override
    public void updateUser(UpdateUserReq req) {
        checkUserExist(req.getId());
        SysUserEntity updateUser = new SysUserEntity();
        BeanUtil.copyProperties(req,updateUser);
        sysUserService.updateUser(updateUser);
    }

    @Override
    public SysUserRes getById(Long id) {
        SysUserEntity sysUserEntity = checkUserExist(id);
        SysUserRes sysUserRes = new SysUserRes();
        BeanUtil.copyProperties(sysUserEntity,sysUserRes);
        sysUserRes.setPassword(DesensitizedUtil.password(sysUserRes.getPassword()));
        sysUserRes.setPhone(DesensitizedUtil.mobilePhone(sysUserRes.getPhone()));
        return sysUserRes;
    }

    @Override
    public BasePage<SysUserRes> list(UserListReq req) {
        Page<Object> pages= PageHelper.startPage(req.getPageNo(), req.getPageSize());
        QueryUserBo queryUserBo = new QueryUserBo();
        BeanUtil.copyProperties(req,queryUserBo);
        List<SysUserEntity> sysUserEntityList= sysUserService.selectUserList(queryUserBo);

        List<SysUserRes> list=sysUserEntityList.stream()
                .map(sysUserEntity -> {
                    SysUserRes sysUserRes = new SysUserRes();
                    BeanUtil.copyProperties(sysUserEntity,sysUserRes);
                    sysUserRes.setPassword(DesensitizedUtil.password(sysUserRes.getPassword()));
                    return sysUserRes;
                }).toList();
                return BasePage.generateResult(pages.getPages(), pages.getTotal(),list);
    }

    @Override

    public void addUserRole(AddUserRoleReq req) {
        // 1.校验用户是否存在
        checkUserExist(req.getUserId());

        if (CollectionUtil.isEmpty(req.getRoleIds())){
            sysUserRoleService.addUserRoles(req.getUserId(), null);
            return;
        }
        QueryRoleBo queryRoleBo=new QueryRoleBo();
        queryRoleBo.setIds(req.getRoleIds());
        queryRoleBo.setStatusList(Collections.singletonList(ActiveEnum.ACTIVE.name()));
        // 3.校验角色是否合法
        List<SysRoleEntity> sysRoleEntityList = sysRoleService.selectRoleList(queryRoleBo);
        if (CollectionUtil.isEmpty(sysRoleEntityList)
                ||req.getRoleIds().size()!=sysRoleEntityList.size()){
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("有角色id不存在");
        }

        List<SysUserRoleEntity> list=new ArrayList<>();
        for (Long roleId : req.getRoleIds()) {
            SysUserRoleEntity sysUserRoleEntity = new SysUserRoleEntity();
            sysUserRoleEntity.setUserId(req.getUserId());
            sysUserRoleEntity.setRoleId(roleId);
            list.add(sysUserRoleEntity);
        }
        sysUserRoleService.addUserRoles(req.getUserId(), list);
    }


    private SysUserEntity checkUserExist(Long id){
        SysUserEntity sysUserEntity = sysUserService.getUserById(id);
        if (null==sysUserEntity){
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("用户不存在");
        }
        return sysUserEntity;
    }
}
