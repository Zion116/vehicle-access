package com.vehicle.mapper;

import com.vehicle.domains.entity.SysUserRoleEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户角色关联表 Mapper 接口
 */
@Mapper
public interface SysUserRoleMapper {

    /**
     * 批量添加用户角色关联
     * @param list 关联实体列表
     * @return 影响行数
     */
    int batchInsert(@Param("list") List<SysUserRoleEntity> list);

    /**
     * 单个添加用户角色关联
     * @param record 关联实体
     * @return 影响行数
     */
    int insert(SysUserRoleEntity record);

    /**
     * 根据用户ID删除所有角色关联
     * @param userId 用户ID
     * @return 影响行数
     */
    int deleteByUserId(@Param("userId") Long userId);

    /**
     * 删除特定的用户角色关联
     * @param userId 用户ID
     * @param roleId 角色ID
     * @return 影响行数
     */
    int deleteUserRole(@Param("userId") Long userId, @Param("roleId") Long roleId);

    /**
     * 根据用户ID查询拥有的角色ID集合
     * @param userId 用户ID
     * @return 角色ID列表
     */
    List<Long> selectRoleIdsByUserId(@Param("userId") Long userId);
}