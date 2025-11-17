package com.rbac.learn.controller;

import com.rbac.learn.dto.*;
import com.rbac.learn.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request){
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request){
        authService.register(request);
        return ResponseEntity.ok("User registered");
    }

    @PostMapping("/create-admin")
public ResponseEntity<String> createAdmin(@RequestBody RegisterRequest request) {
    authService.registerAdmin(request);
    return ResponseEntity.ok("Admin created successfully");
}

}
