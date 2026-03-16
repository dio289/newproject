package com.manufacture.ops.modules.system.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.manufacture.ops.modules.system.entity.SysUser;

public interface SysUserService extends IService<SysUser> {
    Page<SysUser> pageUsers(long current, long size, String keyword, Long deptId, Integer status);

    SysUser getByUsername(String username);

    UserAuthInfo getUserAuthInfo(Long userId);

    void saveUserWithRoles(SysUser user);

    void updateUserWithRoles(SysUser user);
}
