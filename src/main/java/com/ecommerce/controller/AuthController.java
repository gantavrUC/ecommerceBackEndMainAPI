package com.ecommerce.controller;

import com.ecommerce.dto.request.RegisterRequest;
import com.ecommerce.dto.response.MessageResponse;
import com.ecommerce.entity.User;
import com.ecommerce.repository.UserRepository;
import com.ecommerce.security.JwtUtil;
import com.ecommerce.service.AuthService;

import org.springframework.security.authentication.*;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	private final AuthService authService;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    public AuthController(
            AuthenticationManager authManager,
            JwtUtil jwtUtil,
            UserRepository userRepository,
            AuthService authService
    ) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
        this.authService = authService;
    }

    @PostMapping("/login")
    public Map<String, String> login(
            @RequestBody User request
    ) {

        authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        User user = userRepository
                .findByUsernameAndDeletedFalse(request.getUsername())
                .get();

        String token = jwtUtil.generateToken(
                user.getUsername(),
                user.getRole().name()
        );

        return Map.of("token", token);
    }
    @PostMapping("/register")
    public MessageResponse register(
            @RequestBody RegisterRequest request
    ) {
        authService.register(
                request.getUsername(),
                request.getPassword()
        );
        return new MessageResponse("User registered successfully");
    }

    
    
    
    
    
    
    
}
