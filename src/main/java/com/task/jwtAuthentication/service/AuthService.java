package com.task.jwtAuthentication.service;

import com.task.jwtAuthentication.dtos.request.LoginRequest;
import com.task.jwtAuthentication.dtos.request.RegisterRequest;
import com.task.jwtAuthentication.dtos.response.AuthResponse;

public interface AuthService {
    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
