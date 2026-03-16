package com.manufacture.ops.modules.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.manufacture.ops.modules.system.entity.SysRole;

import java.util.List;

public interface SysRoleService extends IService<SysRole> {
    List<String> getRoleCodesByUserId(Long userId);

    List<SysRole> getRolesByUserId(Long userId);

    List<Long> getMenuIdsByRoleId(Long roleId);

    void saveRoleWithMenus(SysRole role);

    void updateRoleWithMenus(SysRole role);
}
