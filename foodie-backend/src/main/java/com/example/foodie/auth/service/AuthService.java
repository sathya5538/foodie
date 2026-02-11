package com.example.foodie.auth.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.foodie.auth.dto.AuthResponseDto;
import com.example.foodie.auth.dto.LoginRequestDto;
import com.example.foodie.auth.dto.RegisterRequestDto;
import com.example.foodie.user.entity.User;
import com.example.foodie.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService; // you already have JWT logic

    public AuthResponseDto register(RegisterRequestDto request) {

        // 1️⃣ check duplicate email
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        // 2️⃣ create user
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // 3️⃣ save user
        userRepository.save(user);

        // 4️⃣ generate token
        String token = jwtService.generateToken(user);

        return new AuthResponseDto(token);
    }
    
    public AuthResponseDto login(LoginRequestDto request) {

        // 1️⃣ find user
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid email or password"));

        // 2️⃣ match password (IMPORTANT)
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid email or password");
        }

        // 3️⃣ generate token
        String token = jwtService.generateToken(user);

        return new AuthResponseDto(token);
    }

}
