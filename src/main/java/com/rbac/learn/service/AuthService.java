package com.rbac.learn.service;
import com.rbac.learn.dto.AuthRequest;
import com.rbac.learn.dto.AuthResponse;
import com.rbac.learn.dto.RegisterRequest;

public interface AuthService {
    AuthResponse login(AuthRequest request);
    void register(RegisterRequest request);
    void registerAdmin(RegisterRequest request);
}
