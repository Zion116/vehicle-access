package com.vehicle.service;

import com.vehicle.domains.bo.QueryPermissionBo;
import com.vehicle.domains.entity.SysPermissionEntity;
import com.vehicle.domains.vo.req.sysPermission.PermissionListReq;

import java.util.List;

/**
 * 权限核心服务层接口
 */
public interface SysPermissionService {

    /**
     * 新增权限记录
     * @param entity 权限实体
     */
    void add(SysPermissionEntity entity);

    /**
     * 根据ID物理/逻辑删除
     * @param id 权限ID
     */
    void deleteById(Long id);

    /**
     * 更新权限信息
     * @param entity 权限实体
     */
    void update(SysPermissionEntity entity);

    /**
     * 根据主键查询
     * @param id 权限ID
     * @return 权限实体
     */
    SysPermissionEntity getById(Long id);

    /**
     * 根据条件查询原始实体列表
     * @param queryPermissionBo 查询条件
     * @return 实体集合
     */
    List<SysPermissionEntity> selectList(QueryPermissionBo queryPermissionBo);
}