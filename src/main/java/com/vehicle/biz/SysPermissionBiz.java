package com.vehicle.biz;

import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysPermission.AddPermissionReq;
import com.vehicle.domains.vo.req.sysPermission.AddRolePermissionReq;
import com.vehicle.domains.vo.req.sysPermission.UpdatePermissionReq;
import com.vehicle.domains.vo.req.sysPermission.PermissionListReq;
import com.vehicle.domains.vo.res.SysPermissionRes;
import jakarta.validation.Valid;

/**
 * 权限管理业务逻辑层接口
 */
public interface SysPermissionBiz {

    /**
     * 添加权限
     */
    void addPermission(AddPermissionReq req);

    /**
     * 根据ID删除权限
     */
    void deletePermission(Long id);

    /**
     * 更新权限
     */
    void updatePermission(UpdatePermissionReq req);

    /**
     * 根据ID获取权限详情 (统一命名为 getById)
     */
    SysPermissionRes getPermissionById(Long id);

    /**
     * 分页查询权限列表
     */
    BasePage<SysPermissionRes> list(PermissionListReq req);

}