package com.manufacture.ops.modules.auth.controller;

import com.manufacture.ops.common.api.ApiResponse;
import com.manufacture.ops.modules.auth.dto.LoginRequest;
import com.manufacture.ops.modules.auth.dto.LoginResponse;
import com.manufacture.ops.modules.auth.service.AuthService;
import com.manufacture.ops.modules.system.service.SysMenuService;
import com.manufacture.ops.common.security.SecurityUtils;
import javax.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final SysMenuService menuService;

    @PostMapping("/login")
    public ApiResponse<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ApiResponse.success(authService.login(request));
    }

    @GetMapping("/me")
    public ApiResponse<LoginResponse> me() {
        return ApiResponse.success(authService.currentUser());
    }

    @GetMapping("/menus")
    public ApiResponse<?> menus() {
        return ApiResponse.success(menuService.getMenusByUserId(SecurityUtils.getCurrentUserId()));
    }
}

