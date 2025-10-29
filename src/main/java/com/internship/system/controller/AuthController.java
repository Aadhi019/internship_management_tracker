package com.internship.system.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password) {
        return "Login successful for: " + username;
    }

    @GetMapping("/test")
    public String test() {
        return "Auth endpoint working!";
    }
}
