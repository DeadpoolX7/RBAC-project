package com.rbac.learn.service.impl;

import com.rbac.learn.service.AuthService;
import com.rbac.learn.dto.*;
import com.rbac.learn.entity.*;
import com.rbac.learn.repository.*;
import com.rbac.learn.util.JwtUtil;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authManager;
    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(AuthenticationManager authManager,
                           UserRepository userRepo,
                           RoleRepository roleRepo,
                           PasswordEncoder passwordEncoder,
                           JwtUtil jwtUtil){
        this.authManager = authManager;
        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    @Override
    public AuthResponse login(AuthRequest request) {
        var token = new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword());
        authManager.authenticate(token);
        var user = userRepo.findByUsername(request.getUsername()).orElseThrow();
        String jwt = jwtUtil.generateToken(user.getUsername());
        return new AuthResponse(jwt, "Bearer");
    }

    @Override
    public void register(RegisterRequest request) {
        if (userRepo.existsByUsername(request.getUsername())) throw new RuntimeException("username taken");
        if (userRepo.existsByEmail(request.getEmail())) throw new RuntimeException("email taken");

        Role userRole = roleRepo.findByName("ROLE_USER")
                .orElseGet(() -> roleRepo.save(Role.builder().name("ROLE_USER").build()));

        User u = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(userRole))
                .enabled(true)
                .build();
        userRepo.save(u);
    }

    @Override
public void registerAdmin(RegisterRequest request) {
    if (userRepo.existsByUsername(request.getUsername()))
        throw new RuntimeException("username taken");

    if (userRepo.existsByEmail(request.getEmail()))
        throw new RuntimeException("email taken");

    Role adminRole = roleRepo.findByName("ROLE_ADMIN")
            .orElseGet(() -> roleRepo.save(Role.builder().name("ROLE_ADMIN").build()));

    User u = User.builder()
            .username(request.getUsername())
            .email(request.getEmail())
            .password(passwordEncoder.encode(request.getPassword()))
            .roles(Set.of(adminRole))
            .enabled(true)
            .build();

    userRepo.save(u);
}

}
