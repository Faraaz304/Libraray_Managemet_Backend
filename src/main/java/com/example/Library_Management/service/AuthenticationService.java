package com.example.Library_Management.service;

import com.example.Library_Management.dto.LoginRequestDto;
import com.example.Library_Management.dto.LoginResoponceDto;
import com.example.Library_Management.dto.RegisterRequestDto;
import com.example.Library_Management.repository.UserRepository;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;


    public User RegisterNormalUser(RegisterRequestDto registerRequestDto) {

        if (userRepository.findByUsername(registerRequestDto.getUsername()).isPresent()) {
            throw new UsernameNotFoundException("Username is already Registered");
        }

        Set<String> roles = new HashSet<String>();
        roles.add("ROLE_USER");

        User user  = new User();
        user.setUsername(registerRequestDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setEmail(registerRequestDto.getEmail());
        user.setRoles(roles);

        return  userRepository.save(user);



    }
    public User RegisterAdminUser(RegisterRequestDto registerRequestDto){
        if (userRepository.findByUsername(registerRequestDto.getUsername()).isPresent()) {
            throw new UsernameNotFoundException("Username is already Registered");
        }
        Set<String> roles = new HashSet<String>();
        roles.add("ROLE_ADMIN");
        roles.add("ROLE_USER");

        User user  = new User();
        user.setUsername(registerRequestDto.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setEmail(registerRequestDto.getEmail());
        user.setRoles(roles);

        return  userRepository.save(user);

    }
    public LoginResoponceDto login(LoginRequestDto loginRequestDto) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );

        User user = userRepository.findByUsername(loginRequestDto.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));
        String token = jwtService.generateToken();
        return loginRequestDto.builder()
                .token(token)
                .username(user.getUsername())
                .roles(user.getRoles())
                .build();

    }
}
