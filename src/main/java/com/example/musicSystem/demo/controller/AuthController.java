package com.example.musicSystem.demo.controller;


import com.example.musicSystem.demo.dto.LoginRequest;
import com.example.musicSystem.demo.dto.RegisterRequest;
import com.example.musicSystem.demo.entity.User;
import com.example.musicSystem.demo.service.AuthService;
import com.example.musicSystem.demo.util.Role;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;


@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest r) {
        Role role = Role.USER;
        if ("ADMIN".equalsIgnoreCase(r.getRole())) role = Role.ADMIN;
        User u = authService.register(r.getUsername(), r.getPassword(), role);
        return "Registered user " + u.getUsername();
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest r) {
        String token = authService.login(r.getUsername(), r.getPassword());
        return token;
    }

    @GetMapping("/me")
    public User me(@RequestHeader(value="X-Auth-Token", required=false) String token) {
        User u = authService.findByToken(token);
        if (u==null) throw new RuntimeException("Not authenticated");
        // do not return password hash in real app - here just simple
        u.setPasswordHash(null);
        return u;
    }
}
