package com.manufacture.ops.modules.auth.service;

import com.manufacture.ops.modules.auth.dto.LoginRequest;
import com.manufacture.ops.modules.auth.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);

    LoginResponse currentUser();
}
