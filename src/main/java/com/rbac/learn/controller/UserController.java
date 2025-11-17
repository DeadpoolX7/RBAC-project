package com.rbac.learn.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;
import com.rbac.learn.entity.User;
import com.rbac.learn.service.UserService;
@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/me")
public ResponseEntity<?> me(Authentication authentication) {
    String username = authentication.getName();
    User user = userService.findByUsername(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
    return ResponseEntity.ok(user);
}


    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin-only")
    public String adminOnly() {
        return "admin data";
    }

    @PreAuthorize("hasAuthority('user:read')")
    @GetMapping("/read")
    public String readUser() {
        return "read permission allowed";
    }
}
