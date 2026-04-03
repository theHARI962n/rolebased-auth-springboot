package com.auth.authsystem.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class TestController {

    @GetMapping("/user/hello")
    public String userHello() {
        return "Hello USER!";
    }

    @GetMapping("/admin/hello")
    public String adminHello() {
        return "Hello ADMIN!";
    }
}