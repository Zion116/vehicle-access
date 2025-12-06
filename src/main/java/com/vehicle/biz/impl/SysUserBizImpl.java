package com.vehicle.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import com.vehicle.biz.SysUserBiz;
import com.vehicle.domains.entity.SysUserEntity;
import com.vehicle.domains.vo.sysUser.AddUserReq;
import com.vehicle.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class SysUserBizImpl implements SysUserBiz {
    @Resource
    private SysUserService sysUserService;
    @Override
    public void addUser(AddUserReq req) {
        SysUserEntity sysUserEntity = new SysUserEntity();
        BeanUtil.copyProperties(req,sysUserEntity);
        sysUserService.add(sysUserEntity);
    }
}
