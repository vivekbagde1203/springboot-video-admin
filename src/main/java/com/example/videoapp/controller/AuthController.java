package com.example.videoapp.controller;

import com.example.videoapp.dto.AuthRequest;
import com.example.videoapp.dto.AuthResponse;
import com.example.videoapp.model.User;
import com.example.videoapp.repository.UserRepository;
import com.example.videoapp.service.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserRepository userRepo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    public AuthController(UserRepository userRepo, PasswordEncoder encoder, JwtService jwtService){
        this.userRepo = userRepo; this.encoder = encoder; this.jwtService = jwtService;
    }

    @PostMapping("/signup")
    public String signup(@RequestBody AuthRequest req){
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPassword(encoder.encode(req.getPassword()));
        u.setRoles(Set.of("ROLE_USER"));
        userRepo.save(u);
        return "ok";
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest req){
        User user = userRepo.findByUsername(req.getUsername()).orElseThrow(() -> new RuntimeException("User not found"));
        if(!encoder.matches(req.getPassword(), user.getPassword())) throw new RuntimeException("Bad creds");
        String token = jwtService.generateToken(user.getUsername(), user.getRoles());
        return new AuthResponse(token);
    }
}
