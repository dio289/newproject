package com.manufacture.ops.modules.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.manufacture.ops.modules.system.entity.SysRole;
import com.manufacture.ops.modules.system.entity.SysUser;
import com.manufacture.ops.modules.system.entity.SysUserRole;
import com.manufacture.ops.modules.system.mapper.SysUserMapper;
import com.manufacture.ops.modules.system.mapper.SysUserRoleMapper;
import com.manufacture.ops.modules.system.service.SysMenuService;
import com.manufacture.ops.modules.system.service.SysRoleService;
import com.manufacture.ops.modules.system.service.SysUserService;
import com.manufacture.ops.modules.system.service.UserAuthInfo;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    private final SysRoleService roleService;
    private final SysMenuService menuService;
    private final SysUserRoleMapper userRoleMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Page<SysUser> pageUsers(long current, long size, String keyword, Long deptId, Integer status) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<SysUser>()
                .eq(SysUser::getDeleted, 0)
                .and(StringUtils.isNotBlank(keyword), w -> w.like(SysUser::getUsername, keyword).or().like(SysUser::getNickname, keyword))
                .eq(deptId != null, SysUser::getDeptId, deptId)
                .eq(status != null, SysUser::getStatus, status)
                .orderByDesc(SysUser::getId);
        Page<SysUser> page = page(new Page<>(current, size), wrapper);
        page.getRecords().forEach(user -> user.setRoleIds(userRoleMapper.selectRoleIdsByUserId(user.getId())));
        return page;
    }

    @Override
    public SysUser getByUsername(String username) {
        return baseMapper.selectByUsername(username);
    }

    @Override
    public UserAuthInfo getUserAuthInfo(Long userId) {
        SysUser user = getById(userId);
        List<SysRole> roles = roleService.getRolesByUserId(userId);
        return UserAuthInfo.builder()
                .user(user)
                .roles(roles)
                .permissions(menuService.getPermissionsByUserId(userId))
                .menus(menuService.getMenusByUserId(userId))
                .build();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveUserWithRoles(SysUser user) {
        if (StringUtils.isBlank(user.getPassword())) {
            user.setPassword("Admin@123");
        }
        if (!user.getPassword().startsWith("$2")) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        user.setDeleted(0);
        save(user);
        saveUserRoles(user.getId(), user.getRoleIds());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateUserWithRoles(SysUser user) {
        SysUser dbUser = getById(user.getId());
        if (StringUtils.isBlank(user.getPassword())) {
            user.setPassword(dbUser.getPassword());
        } else if (!user.getPassword().startsWith("$2")) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        updateById(user);
        userRoleMapper.deleteByUserId(user.getId());
        saveUserRoles(user.getId(), user.getRoleIds());
    }

    private void saveUserRoles(Long userId, List<Long> roleIds) {
        if (roleIds == null || roleIds.isEmpty()) {
            return;
        }
        List<SysUserRole> relationList = new ArrayList<>();
        for (Long roleId : roleIds) {
            SysUserRole relation = new SysUserRole();
            relation.setUserId(userId);
            relation.setRoleId(roleId);
            relationList.add(relation);
        }
        relationList.forEach(userRoleMapper::insert);
    }
}
