package com.manufacture.ops.modules.system.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.common.api.PageResponse;
import com.manufacture.ops.common.logging.OperationLog;
import com.manufacture.ops.modules.system.entity.SysDept;
import com.manufacture.ops.modules.system.entity.SysLoginLog;
import com.manufacture.ops.modules.system.entity.SysMenu;
import com.manufacture.ops.modules.system.entity.SysNotice;
import com.manufacture.ops.modules.system.entity.SysOperationLog;
import com.manufacture.ops.modules.system.entity.SysRole;
import com.manufacture.ops.modules.system.entity.SysUser;
import com.manufacture.ops.modules.system.service.SysDeptService;
import com.manufacture.ops.modules.system.service.SysLoginLogService;
import com.manufacture.ops.modules.system.service.SysMenuService;
import com.manufacture.ops.modules.system.service.SysNoticeService;
import com.manufacture.ops.modules.system.service.SysOperationLogService;
import com.manufacture.ops.modules.system.service.SysRoleService;
import com.manufacture.ops.modules.system.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/system")
@RequiredArgsConstructor
public class SystemController {

    private final SysUserService userService;
    private final SysRoleService roleService;
    private final SysMenuService menuService;
    private final SysDeptService deptService;
    private final SysNoticeService noticeService;
    private final SysLoginLogService loginLogService;
    private final SysOperationLogService operationLogService;

    @GetMapping("/users")
    @PreAuthorize("hasAnyAuthority('ROLE_SUPER_ADMIN','sys:user:list')")
    public ApiResponse<PageResponse<SysUser>> users(@RequestParam(defaultValue = "1") long current,
                                                    @RequestParam(defaultValue = "10") long size,
                                                    @RequestParam(required = false) String keyword,
                                                    @RequestParam(required = false) Long deptId,
                                                    @RequestParam(required = false) Integer status) {
        Page<SysUser> page = userService.pageUsers(current, size, keyword, deptId, status);
        return ApiResponse.success(PageResponse.<SysUser>builder()
                .records(page.getRecords())
                .total(page.getTotal())
                .current(page.getCurrent())
                .size(page.getSize())
                .build());
    }

    @GetMapping("/users/{id}")
    public ApiResponse<SysUser> userDetail(@PathVariable Long id) {
        SysUser user = userService.getById(id);
        user.setRoleIds(roleService.getRolesByUserId(id).stream().map(SysRole::getId).collect(Collectors.toList()));
        return ApiResponse.success(user);
    }

    @PostMapping("/users")
    @OperationLog(module = "User Management", type = "Create")
    public ApiResponse<Void> saveUser(@RequestBody SysUser user) {
        userService.saveUserWithRoles(user);
        return ApiResponse.success("Saved successfully", null);
    }

    @PutMapping("/users/{id}")
    @OperationLog(module = "User Management", type = "Update")
    public ApiResponse<Void> updateUser(@PathVariable Long id, @RequestBody SysUser user) {
        user.setId(id);
        userService.updateUserWithRoles(user);
        return ApiResponse.success("Updated successfully", null);
    }

    @GetMapping("/roles")
    public ApiResponse<List<SysRole>> roles() {
        List<SysRole> roleList = roleService.list();
        roleList.forEach(role -> role.setMenuIds(roleService.getMenuIdsByRoleId(role.getId())));
        return ApiResponse.success(roleList);
    }

    @PostMapping("/roles")
    @OperationLog(module = "Role Management", type = "Create")
    public ApiResponse<Void> saveRole(@RequestBody SysRole role) {
        roleService.saveRoleWithMenus(role);
        return ApiResponse.success("Saved successfully", null);
    }

    @PutMapping("/roles/{id}")
    @OperationLog(module = "Role Management", type = "Update")
    public ApiResponse<Void> updateRole(@PathVariable Long id, @RequestBody SysRole role) {
        role.setId(id);
        roleService.updateRoleWithMenus(role);
        return ApiResponse.success("Updated successfully", null);
    }

    @GetMapping("/menus")
    public ApiResponse<List<SysMenu>> menus() {
        return ApiResponse.success(menuService.list());
    }

    @GetMapping("/depts")
    public ApiResponse<List<SysDept>> depts() {
        return ApiResponse.success(deptService.list());
    }

    @GetMapping("/notices")
    public ApiResponse<List<SysNotice>> notices() {
        return ApiResponse.success(noticeService.list());
    }

    @PostMapping("/notices")
    @OperationLog(module = "Notice Management", type = "Create")
    public ApiResponse<Void> saveNotice(@RequestBody SysNotice notice) {
        noticeService.save(notice);
        return ApiResponse.success("Saved successfully", null);
    }

    @PutMapping("/notices/{id}")
    @OperationLog(module = "Notice Management", type = "Update")
    public ApiResponse<Void> updateNotice(@PathVariable Long id, @RequestBody SysNotice notice) {
        notice.setId(id);
        noticeService.updateById(notice);
        return ApiResponse.success("Updated successfully", null);
    }

    @GetMapping("/logins")
    public ApiResponse<List<SysLoginLog>> loginLogs() {
        return ApiResponse.success(loginLogService.lambdaQuery().orderByDesc(SysLoginLog::getLoginTime).list());
    }

    @GetMapping("/operations")
    public ApiResponse<List<SysOperationLog>> operationLogs() {
        return ApiResponse.success(operationLogService.lambdaQuery().orderByDesc(SysOperationLog::getOperateTime).list());
    }
}