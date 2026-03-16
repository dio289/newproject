package com.manufacture.ops.modules.auth.service;

import com.manufacture.ops.common.exception.BusinessException;
import com.manufacture.ops.common.security.JwtTokenProvider;
import com.manufacture.ops.common.security.SecurityUtils;
import com.manufacture.ops.common.security.UserPrincipal;
import com.manufacture.ops.modules.auth.dto.LoginRequest;
import com.manufacture.ops.modules.auth.dto.LoginResponse;
import com.manufacture.ops.modules.system.entity.SysLoginLog;
import com.manufacture.ops.modules.system.entity.SysRole;
import com.manufacture.ops.modules.system.entity.SysUser;
import com.manufacture.ops.modules.system.service.SysLoginLogService;
import com.manufacture.ops.modules.system.service.SysMenuService;
import com.manufacture.ops.modules.system.service.SysRoleService;
import com.manufacture.ops.modules.system.service.SysUserService;
import com.manufacture.ops.modules.system.service.UserAuthInfo;
import javax.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final SysUserService userService;
    private final SysRoleService roleService;
    private final SysMenuService menuService;
    private final SysLoginLogService loginLogService;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;
    private final StringRedisTemplate redisTemplate;
    private final HttpServletRequest request;

    @Override
    public LoginResponse login(LoginRequest requestBody) {
        SysUser user = userService.getByUsername(requestBody.getUsername());
        if (user == null || user.getDeleted() != null && user.getDeleted() == 1) {
            saveLoginLog(requestBody.getUsername(), 0, "Username does not exist");
            throw new BusinessException("Invalid username or password");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            saveLoginLog(requestBody.getUsername(), 0, "User is disabled");
            throw new BusinessException("Account is disabled");
        }
        if (!passwordEncoder.matches(requestBody.getPassword(), user.getPassword())) {
            saveLoginLog(requestBody.getUsername(), 0, "Password is incorrect");
            throw new BusinessException("Invalid username or password");
        }
        List<SysRole> roles = roleService.getRolesByUserId(user.getId());
        List<String> roleCodes = roles.stream().map(SysRole::getRoleCode).collect(Collectors.toList());
        List<String> permissions = menuService.getPermissionsByUserId(user.getId());
        List<String> authorities = new ArrayList<>();
        roleCodes.forEach(code -> authorities.add("ROLE_" + code));
        authorities.addAll(permissions);
        String token = jwtTokenProvider.createToken(new UserPrincipal(user.getId(), user.getUsername(), user.getNickname(), authorities));
        user.setLastLoginTime(LocalDateTime.now());
        userService.updateById(user);
        try {
            redisTemplate.opsForValue().set("ops:last-login:" + user.getId(), LocalDateTime.now().toString(), 24, TimeUnit.HOURS);
        } catch (Exception ignored) {
        }
        saveLoginLog(user.getUsername(), 1, "Login success");
        return LoginResponse.builder()
                .token(token)
                .userId(user.getId())
                .username(user.getUsername())
                .nickname(user.getNickname())
                .roles(roleCodes)
                .permissions(permissions)
                .build();
    }

    @Override
    public LoginResponse currentUser() {
        Long userId = SecurityUtils.getCurrentUserId();
        UserAuthInfo authInfo = userService.getUserAuthInfo(userId);
        return LoginResponse.builder()
                .userId(authInfo.getUser().getId())
                .username(authInfo.getUser().getUsername())
                .nickname(authInfo.getUser().getNickname())
                .roles(authInfo.getRoles().stream().map(SysRole::getRoleCode).collect(Collectors.toList()))
                .permissions(authInfo.getPermissions())
                .build();
    }

    private void saveLoginLog(String username, int status, String message) {
        SysLoginLog log = new SysLoginLog();
        log.setUsername(username);
        log.setStatus(status);
        log.setMessage(message);
        log.setLoginIp(request.getRemoteAddr());
        log.setLoginLocation("Local Demo Environment");
        log.setBrowser(request.getHeader("User-Agent"));
        log.setOs("Unknown");
        log.setLoginTime(LocalDateTime.now());
        loginLogService.save(log);
    }
}