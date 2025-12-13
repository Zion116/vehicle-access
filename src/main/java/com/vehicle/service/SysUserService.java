package com.vehicle.service;

import com.vehicle.domains.bo.QueryUserBo;
import com.vehicle.domains.entity.SysUserEntity;
import com.vehicle.domains.vo.req.sysUser.GetUserPageReq;
import com.vehicle.domains.vo.res.SysUserRes;

import java.util.List;


public interface SysUserService {
    void add(SysUserEntity sysUserEntity);

    void deleteUserById(Long id);

    SysUserEntity getUserById(Long id);

    void updateUser(SysUserEntity sysUserEntity);


    List<SysUserEntity> selectUserList(QueryUserBo queryUserBo);
}
