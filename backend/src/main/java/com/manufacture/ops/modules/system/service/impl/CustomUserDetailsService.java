package com.manufacture.ops.modules.system.service.impl;

import com.manufacture.ops.modules.system.entity.SysRole;
import com.manufacture.ops.modules.system.entity.SysUser;
import com.manufacture.ops.modules.system.service.SysMenuService;
import com.manufacture.ops.modules.system.service.SysRoleService;
import com.manufacture.ops.modules.system.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final SysUserService userService;
    private final SysRoleService roleService;
    private final SysMenuService menuService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser user = userService.getByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在");
        }
        List<String> authorities = new ArrayList<>();
        for (SysRole role : roleService.getRolesByUserId(user.getId())) {
            authorities.add("ROLE_" + role.getRoleCode());
        }
        authorities.addAll(menuService.getPermissionsByUserId(user.getId()));
        return User.withUsername(user.getUsername())
                .password(user.getPassword())
                .authorities(authorities.toArray(String[]::new))
                .disabled(user.getStatus() != null && user.getStatus() == 0)
                .build();
    }
}
