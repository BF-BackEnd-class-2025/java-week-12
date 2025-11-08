package com.example.tasks.service;

import com.example.tasks.dto.*;
import com.example.tasks.model.User;
import com.example.tasks.repository.UserRepository;
import com.example.tasks.security.JwtUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class AuthService
{

    private final UserRepository userRepo;
    private final BCryptPasswordEncoder encoder;
    private final JwtUtils jwt;

    public AuthService(UserRepository userRepo, BCryptPasswordEncoder encoder, JwtUtils jwt)
    {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    public void register(RegisterRequestDTO dto)
    {
        if (userRepo.existsByEmail(dto.getEmail()))
        {
            throw new IllegalArgumentException("Email already in use");
        }
        User u = new User();
        u.setFullName(dto.getFullName());
        u.setEmail(dto.getEmail().toLowerCase());
        u.setPasswordHash(encoder.encode(dto.getPassword()));
        userRepo.save(u);
    }

    public AuthResponseDTO login(LoginRequestDTO dto)
    {
        User user = userRepo.findByEmail(dto.getEmail().toLowerCase())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!encoder.matches(dto.getPassword(), user.getPasswordHash()))
        {
            throw new IllegalArgumentException("Invalid credentials");
        }
        String token = jwt.generateToken(user.getEmail(), Map.of("uid", user.getId(), "name", user.getFullName()));
        return new AuthResponseDTO(token);
    }
}
