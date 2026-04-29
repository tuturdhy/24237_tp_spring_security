package com.tp1.tp1.controller;

import com.tp1.tp1.entity.User;
import com.tp1.tp1.repository.UserRepository;
import com.tp1.tp1.security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    // Register
    @PostMapping("/register")
    public String register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole("USER"); // rôle par défaut
        userRepository.save(user);
        return "Utilisateur créé avec succès !";
    }

    // Login → retourne un token JWT
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody User user) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                user.getUsername(), user.getPassword())
        );
        String token = jwtService.generateToken(user.getUsername());
        return Map.of("token", token);
    }
}