package com.example.foodie.user.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.foodie.exception.EmailAlreadyExistsException;
import com.example.foodie.user.dto.UserResponseDto;
import com.example.foodie.user.entity.Role;
import com.example.foodie.user.entity.User;
import com.example.foodie.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(String name, String email, String password) {

        if (userRepository.existsByEmail(email)) {
        	throw new EmailAlreadyExistsException("Email already exists");

        }
        

        User user = new User();
        user.setRole(Role.USER);

        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password)); // ✅ encoded
        return userRepository.save(user);
    }
    
    
  
    @Transactional
    public void promoteToAdmin(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setRole(Role.ADMIN);
    }
    
    
    
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserResponseDto(
                        user.getId(),
                        user.getName(),
                        user.getEmail()
                ))
                .toList();
    }


}
