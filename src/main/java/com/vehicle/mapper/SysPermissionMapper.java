package com.vehicle.mapper;

import com.vehicle.domains.bo.QueryPermissionBo;
import com.vehicle.domains.entity.SysPermissionEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysPermissionMapper {

    /**
     * 新增权限
     * @param record 权限实体
     * @return 影响行数
     */
    int insert(SysPermissionEntity record);

    /**
     * 根据主键删除
     * @param id 权限ID
     * @return 影响行数
     */
    int deleteByPrimaryKey(Long id);

    /**
     * 批量删除
     * @param ids ID集合
     * @return 影响行数
     */
    int deleteByIds(@Param("ids") List<Long> ids);

    /**
     * 动态更新 (只更新非空字段)
     * @param record 权限实体
     * @return 影响行数
     */
    int updateByPrimaryKeySelective(SysPermissionEntity record);

    /**
     * 根据ID查询详情
     * @param id 权限ID
     * @return 权限实体
     */
    SysPermissionEntity selectByPrimaryKey(Long id);

    /**
     * 条件查询列表
     * @param permissionName 权限名称 (模糊查询)
     * @param permissionType 权限类型
     * @param parentId 父ID
     * @param status 状态
     * @return 权限列表
     */
    List<SysPermissionEntity> selectList(QueryPermissionBo bo);
}