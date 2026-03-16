package com.manufacture.ops.modules.system.service;

import com.manufacture.ops.modules.system.entity.SysMenu;
import com.manufacture.ops.modules.system.entity.SysRole;
import com.manufacture.ops.modules.system.entity.SysUser;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class UserAuthInfo {
    private SysUser user;
    private List<SysRole> roles;
    private List<String> permissions;
    private List<SysMenu> menus;
}
