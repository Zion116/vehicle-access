package com.vehicle.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.DesensitizedUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.vehicle.biz.SysUserBiz;
import com.vehicle.domains.bo.QueryUserBo;
import com.vehicle.domains.entity.SysUserEntity;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysUser.AddUserReq;
import com.vehicle.domains.vo.req.sysUser.GetUserPageReq;
import com.vehicle.domains.vo.req.sysUser.UpdateUserReq;
import com.vehicle.domains.vo.req.sysUser.UserListReq;
import com.vehicle.domains.vo.res.SysUserRes;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.function.Function;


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

    @Override
    public void deleteUser(Long id) {
        sysUserService.deleteUserById(id);
    }

    @Override
    public void updateUser(UpdateUserReq req) {
        SysUserEntity sysUserEntity = sysUserService.getUserById(req.getId());

        if(null==sysUserEntity){
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("用户不存在");
        }
        SysUserEntity updateUser = new SysUserEntity();
        BeanUtil.copyProperties(req,updateUser);
        sysUserService.updateUser(updateUser);
    }

    @Override
    public SysUserRes getById(Long id) {
        SysUserEntity sysUserEntity = sysUserService.getUserById(id);
        if (null==sysUserEntity){
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("用户不存在");
        }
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
}
