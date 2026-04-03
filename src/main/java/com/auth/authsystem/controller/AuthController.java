package com.auth.authsystem.controller;

import com.auth.authsystem.dto.ApiResponse;
import com.auth.authsystem.dto.LoginRequest;
import com.auth.authsystem.dto.RegisterRequest;
import com.auth.authsystem.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

//    @PostMapping("/register")
//    public String register(@RequestBody @Valid RegisterRequest request) {
//        return authService.register(request);
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestBody @Valid LoginRequest request) {
//        return authService.login(request);
//    }

    @PostMapping("/register")
    public ApiResponse<?> register(@RequestBody @Valid RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public ApiResponse<?> login(@RequestBody @Valid LoginRequest request) {
        return authService.login(request);
    }


    // create logout api also

}
