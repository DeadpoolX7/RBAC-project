package com.rbac.learn.dto;
import lombok.*;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String tokenType = "Bearer";
}
