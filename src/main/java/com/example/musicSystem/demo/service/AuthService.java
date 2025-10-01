package com.example.musicSystem.demo.service;


import com.example.musicSystem.demo.entity.User;
import com.example.musicSystem.demo.repository.UserRepository;
import com.example.musicSystem.demo.util.Role;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {
    @Autowired private UserRepository userRepo;
    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User register(String username, String password, Role role) {
        if (userRepo.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        String hash = passwordEncoder.encode(password);
        User u = new User(username, hash, role);
        return userRepo.save(u);
    }

    public String login(String username, String password) {
        Optional<User> uOpt = userRepo.findByUsername(username);
        if (!uOpt.isPresent()) throw new RuntimeException("Invalid credentials");
        User u = uOpt.get();
        if (!passwordEncoder.matches(password, u.getPasswordHash())) throw new RuntimeException("Invalid credentials");

        String token = UUID.randomUUID().toString();
        u.setAuthToken(token);
        userRepo.save(u);
        return token;
    }

    public User findByToken(String token) {
        if (token == null) return null;
        return userRepo.findByAuthToken(token).orElse(null);
    }

    public User getByUsername(String username) {
        return userRepo.findByUsername(username).orElse(null);
    }
}
