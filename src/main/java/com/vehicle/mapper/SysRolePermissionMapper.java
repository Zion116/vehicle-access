package com.vehicle.mapper;

import com.vehicle.domains.entity.SysRolePermissionEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SysRolePermissionMapper {

    // 插入单条
    int insert(SysRolePermissionEntity record);

    // 批量插入
    int batchInsert(@Param("list") List<SysRolePermissionEntity> list);

    // 查询某个角色的所有权限ID
    List<Long> selectPermissionIdsByRoleId(Long roleId);

    // 删除某个角色的所有权限关联
    int deleteByRoleId(Long roleId);
}