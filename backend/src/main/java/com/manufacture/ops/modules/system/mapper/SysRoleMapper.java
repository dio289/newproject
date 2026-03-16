package com.manufacture.ops.modules.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.manufacture.ops.modules.system.entity.SysRole;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SysRoleMapper extends BaseMapper<SysRole> {

    @Select("select r.role_code from sys_role r join sys_user_role ur on r.id = ur.role_id where ur.user_id = #{userId} and r.status = 1 order by r.sort")
    List<String> selectRoleCodesByUserId(Long userId);

    @Select("select r.* from sys_role r join sys_user_role ur on r.id = ur.role_id where ur.user_id = #{userId} order by r.sort")
    List<SysRole> selectRolesByUserId(Long userId);
}
