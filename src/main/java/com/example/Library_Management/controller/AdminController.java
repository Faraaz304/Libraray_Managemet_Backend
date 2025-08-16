package com.example.Library_Management.controller;

import com.example.Library_Management.dto.LoginRequestDto;
import com.example.Library_Management.dto.RegisterRequestDto;
import com.example.Library_Management.service.AuthenticationService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/registeradminuser")
    public ResponseEntity<User> RegisterAdminUser(@RequestBody RegisterRequestDto  registerRequestDto) {
        return ResponseEntity.ok(authenticationService.RegisterAdminUser(registerRequestDto));
    }

}
