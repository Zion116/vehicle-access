package com.vehicle.mapper;

import com.vehicle.domains.bo.QueryUserBo;
import com.vehicle.domains.entity.SysUserEntity;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface SysUserMapper {

    int insert(SysUserEntity entity);

    int deleteById(Long id);

    int updateById(SysUserEntity entity);

    SysUserEntity selectById(Long id);

    SysUserEntity selectByUsername(String username);

    SysUserEntity selectByPhone(String phone);

    // 用于分页查询（配合 PageHelper 或自己写 limit）

    List<SysUserEntity> selectUserList(QueryUserBo queryUserBo);
}