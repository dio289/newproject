package com.manufacture.ops.modules.system.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.manufacture.ops.modules.system.entity.SysMenu;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface SysMenuMapper extends BaseMapper<SysMenu> {

    @Select("select distinct m.permission from sys_menu m join sys_role_menu rm on m.id = rm.menu_id join sys_user_role ur on rm.role_id = ur.role_id where ur.user_id = #{userId} and m.status = 1 and m.permission is not null and m.permission <> '' order by m.sort")
    List<String> selectPermissionsByUserId(Long userId);

    @Select("select distinct m.* from sys_menu m join sys_role_menu rm on m.id = rm.menu_id join sys_user_role ur on rm.role_id = ur.role_id where ur.user_id = #{userId} and m.status = 1 and m.visible = 1 order by m.parent_id, m.sort")
    List<SysMenu> selectMenusByUserId(Long userId);
}
