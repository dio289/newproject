package com.manufacture.ops.modules.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.manufacture.ops.modules.system.entity.SysRole;
import com.manufacture.ops.modules.system.entity.SysRoleMenu;
import com.manufacture.ops.modules.system.mapper.SysRoleMapper;
import com.manufacture.ops.modules.system.mapper.SysRoleMenuMapper;
import com.manufacture.ops.modules.system.service.SysRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {

    private final SysRoleMenuMapper roleMenuMapper;

    @Override
    public List<String> getRoleCodesByUserId(Long userId) {
        return baseMapper.selectRoleCodesByUserId(userId);
    }

    @Override
    public List<SysRole> getRolesByUserId(Long userId) {
        return baseMapper.selectRolesByUserId(userId);
    }

    @Override
    public List<Long> getMenuIdsByRoleId(Long roleId) {
        return roleMenuMapper.selectMenuIdsByRoleId(roleId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void saveRoleWithMenus(SysRole role) {
        save(role);
        saveRoleMenus(role.getId(), role.getMenuIds());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateRoleWithMenus(SysRole role) {
        updateById(role);
        roleMenuMapper.deleteByRoleId(role.getId());
        saveRoleMenus(role.getId(), role.getMenuIds());
    }

    private void saveRoleMenus(Long roleId, List<Long> menuIds) {
        if (menuIds == null || menuIds.isEmpty()) {
            return;
        }
        List<SysRoleMenu> relationList = new ArrayList<>();
        for (Long menuId : menuIds) {
            SysRoleMenu relation = new SysRoleMenu();
            relation.setRoleId(roleId);
            relation.setMenuId(menuId);
            relationList.add(relation);
        }
        relationList.forEach(roleMenuMapper::insert);
    }
}
