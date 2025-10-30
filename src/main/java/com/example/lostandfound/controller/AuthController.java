package com.example.lostandfound.controller;

import com.example.lostandfound.model.User;
import com.example.lostandfound.payload.*;
import com.example.lostandfound.repository.UserRepository;
import com.example.lostandfound.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    JwtUtils jwtUtils;

    @PostMapping("/signup")
    public Object registerUser(@RequestBody SignupRequest signUpRequest) {
        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return java.util.Collections.singletonMap("error", "Email already in use");
        }
        User u = User.builder()
                .name(signUpRequest.getName())
                .email(signUpRequest.getEmail())
                .password(passwordEncoder.encode(signUpRequest.getPassword()))
                .role(signUpRequest.getRole() == null ? com.example.lostandfound.model.Role.USER : signUpRequest.getRole())
                .build();
        userRepository.save(u);
        String token = jwtUtils.generateJwtToken(u.getEmail());
        return new JwtResponse(token, u.getEmail(), u.getName());
    }

    @PostMapping("/signin")
    public Object authenticateUser(@RequestBody LoginRequest loginRequest) {
        User u = userRepository.findByEmail(loginRequest.getEmail()).orElse(null);
        if (u == null) return java.util.Collections.singletonMap("error", "Invalid credentials");
        if (!passwordEncoder.matches(loginRequest.getPassword(), u.getPassword()))
            return java.util.Collections.singletonMap("error", "Invalid credentials");
        String token = jwtUtils.generateJwtToken(u.getEmail());
        return new JwtResponse(token, u.getEmail(), u.getName());
    }
}
