package com.manufacture.ops.modules.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.manufacture.ops.modules.system.entity.SysUserRole;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    @Delete("delete from sys_user_role where user_id = #{userId}")
    void deleteByUserId(Long userId);

    @Select("select role_id from sys_user_role where user_id = #{userId}")
    List<Long> selectRoleIdsByUserId(Long userId);
}
