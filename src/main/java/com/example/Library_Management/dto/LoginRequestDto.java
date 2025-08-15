package com.example.Library_Management.dto;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginRequestDto  {
    private String username;
    private String password;

}
