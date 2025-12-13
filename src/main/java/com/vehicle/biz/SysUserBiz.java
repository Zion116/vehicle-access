package com.vehicle.biz;

import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysUser.AddUserReq;
import com.vehicle.domains.vo.req.sysUser.GetUserPageReq;
import com.vehicle.domains.vo.req.sysUser.UpdateUserReq;
import com.vehicle.domains.vo.req.sysUser.UserListReq;
import com.vehicle.domains.vo.res.SysUserRes;

import java.util.List;

public interface SysUserBiz {
    void addUser(AddUserReq req);

    void deleteUser(Long id);

    void updateUser(UpdateUserReq updateUserReq);

    SysUserRes getById(Long id);

    BasePage<SysUserRes> list(UserListReq userListReq);
}