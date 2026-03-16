package com.manufacture.ops.modules.system.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.manufacture.ops.modules.system.entity.SysMenu;

import java.util.List;

public interface SysMenuService extends IService<SysMenu> {
    List<String> getPermissionsByUserId(Long userId);

    List<SysMenu> getMenusByUserId(Long userId);
}
