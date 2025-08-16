package com.example.Library_Management.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Set;
@Data
@Builder
public class LoginResoponceDto {
    private String username;
    private String token;
    public Set<String> roles;
}
