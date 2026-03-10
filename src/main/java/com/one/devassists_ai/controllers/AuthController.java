package com.one.devassists_ai.controllers;

import com.one.devassists_ai.entity.Users;
import com.one.devassists_ai.models.ApiResponse;
import com.one.devassists_ai.models.auth.LoginResponse;
import com.one.devassists_ai.models.auth.UserLogin;
import com.one.devassists_ai.models.auth.UserRegister;
import com.one.devassists_ai.services.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Users>> register(@Valid @RequestBody UserRegister request) {
        Users user = authService.registerUser(request);
        return ResponseEntity.status(201).body(ApiResponse.created(user));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody UserLogin request) {
        LoginResponse res = authService.loginUser(request);
        return ResponseEntity.ok(ApiResponse.success(res));
    }

}
