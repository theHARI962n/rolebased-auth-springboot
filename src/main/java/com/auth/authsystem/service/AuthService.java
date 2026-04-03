package com.auth.authsystem.service;

import com.auth.authsystem.dto.ApiResponse;
import com.auth.authsystem.dto.LoginRequest;
import com.auth.authsystem.dto.RegisterRequest;
import com.auth.authsystem.entity.Role;
import com.auth.authsystem.entity.User;
import com.auth.authsystem.exception.CustomException;
import com.auth.authsystem.repository.UserRepository;
import com.auth.authsystem.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    private final JwtUtil jwtUtil;

    public ApiResponse<?> register(RegisterRequest request) {

        // check if email already exists
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
//            return "Email already in use!";
            throw new CustomException("Email already in use");
        }

        // create user
        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.ROLE_USER) // default role
                .build();

        userRepository.save(user);

        return new ApiResponse<>(
                "success",
                "User registered successfully",
                null
        );
    }

    public ApiResponse<?> login(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new CustomException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
//            throw new RuntimeException("Invalid password");
            throw new CustomException("Invalid password");
        }

        String token = jwtUtil.generateToken(
                user.getEmail(),
                user.getRole().name()
        );

        return new ApiResponse<>(
                "success",
                "Login successful",
                token
        );
    }
}