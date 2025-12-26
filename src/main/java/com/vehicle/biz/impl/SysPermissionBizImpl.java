package com.vehicle.biz.impl;

import cn.hutool.core.bean.BeanUtil;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.vehicle.biz.SysPermissionBiz;
import com.vehicle.domains.bo.QueryPermissionBo;
import com.vehicle.domains.entity.SysPermissionEntity;
import com.vehicle.domains.vo.BasePage;
import com.vehicle.domains.vo.req.sysPermission.AddPermissionReq;
import com.vehicle.domains.vo.req.sysPermission.AddRolePermissionReq;
import com.vehicle.domains.vo.req.sysPermission.PermissionListReq;
import com.vehicle.domains.vo.req.sysPermission.UpdatePermissionReq;
import com.vehicle.domains.vo.res.SysPermissionRes;
import com.vehicle.enums.PermissionTypeEnum;
import com.vehicle.exception.VehicleAccessException;
import com.vehicle.service.SysPermissionService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysPermissionBizImpl implements SysPermissionBiz {

    @Resource
    private SysPermissionService sysPermissionService;

    @Override
    public void addPermission(AddPermissionReq req) {
        SysPermissionEntity entity = new SysPermissionEntity();
        BeanUtil.copyProperties(req, entity);
        sysPermissionService.add(entity);
    }

    @Override
    public void deletePermission(Long id) {
        sysPermissionService.deleteById(id);
    }

    @Override
    public void updatePermission(UpdatePermissionReq req) {
        // 先检查是否存在
        SysPermissionEntity existEntity = sysPermissionService.getById(req.getId());
        if (null == existEntity) {
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("权限不存在");
        }
        SysPermissionEntity updateEntity = new SysPermissionEntity();
        BeanUtil.copyProperties(req, updateEntity);
        sysPermissionService.update(updateEntity);
    }

    @Override
    public SysPermissionRes getPermissionById(Long id) {
        SysPermissionEntity entity = sysPermissionService.getById(id);
        if (null == entity) {
            throw VehicleAccessException.DATA_NOT_EXIST.newInstance("权限不存在");
        }
        SysPermissionRes res = new SysPermissionRes();
        BeanUtil.copyProperties(entity, res);
        res.setStatusDesc(String.valueOf(PermissionTypeEnum.valueOf(res.getPermissionType())));
        return res;
    }

    @Override
    public BasePage<SysPermissionRes> list(PermissionListReq req) {
        // 1. 开启分页 (PageHelper 必须在查询语句之前)
        Page<SysPermissionEntity> pages = PageHelper.startPage(req.getPageNo(), req.getPageSize());

        // 2. 将视图层 Req 转换为业务层查询 BO
        QueryPermissionBo queryPermissionBo = new QueryPermissionBo();
        BeanUtil.copyProperties(req, queryPermissionBo);

        // 3. 调用 Service 获取实体列表
        List<SysPermissionEntity> sysPermissionEntityList = sysPermissionService.selectList(queryPermissionBo);

        // 4. 将 Entity 转换为 Res 返回给前端
        List<SysPermissionRes> list = sysPermissionEntityList.stream()
                .map(entity -> {
                    SysPermissionRes res = new SysPermissionRes();
                    BeanUtil.copyProperties(entity, res);
                    res.setStatusDesc(String.valueOf(PermissionTypeEnum.valueOf(res.getPermissionType())));
                    return res;
                })
                .toList();

        return BasePage.generateResult(pages.getPages(), pages.getTotal(), list);
    }


}