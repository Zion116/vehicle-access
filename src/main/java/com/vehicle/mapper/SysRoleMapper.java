package com.vehicle.mapper;

import com.vehicle.domains.bo.QueryRoleBo;
import com.vehicle.domains.entity.SysRoleEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface SysRoleMapper {

    int insert(SysRoleEntity entity);

    int deleteById(@Param("id") Long id);

    int updateById(SysRoleEntity entity);

    SysRoleEntity selectById(@Param("id") Long id);

    List<SysRoleEntity> selectPage(QueryRoleBo queryRoleBo);

}