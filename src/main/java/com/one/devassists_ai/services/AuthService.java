package com.one.devassists_ai.services;

import com.one.devassists_ai.entity.CustomUserPrincipal;
import com.one.devassists_ai.entity.Users;
import com.one.devassists_ai.exception.ConflictException;
import com.one.devassists_ai.exception.ResourceNotFoundException;
import com.one.devassists_ai.models.auth.LoginResponse;
import com.one.devassists_ai.models.auth.UserLogin;
import com.one.devassists_ai.models.auth.UserRegister;
import com.one.devassists_ai.repository.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@Slf4j
public class AuthService {

    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(
            UsersRepository usersRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService,
            AuthenticationManager authenticationManager
    ) {
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Transactional
    public Users registerUser(UserRegister request) {
        if (usersRepository.existsByEmail(request.getEmail())) {
            throw new ConflictException("Email already exists");
        }
        Users user = new Users();
        user.setEmail(request.getEmail());
        user.setName(request.getName());
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        return usersRepository.save(user);
    }

    public LoginResponse loginUser(UserLogin request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        Users user = usersRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        CustomUserPrincipal principal = new CustomUserPrincipal(user, Collections.emptyList());
        String token = jwtService.generateToken(principal);

        return new LoginResponse(user.getName(), user.getEmail(), token);
    }
}