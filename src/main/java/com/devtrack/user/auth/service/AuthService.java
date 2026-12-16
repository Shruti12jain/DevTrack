package com.devtrack.backend.auth.service;

import com.devtrack.backend.user.dto.RegisterRequest;
import com.devtrack.backend.user.dto.RegisterResponse;
import com.devtrack.backend.user.entity.User;
import com.devtrack.backend.user.enums.Role;
import com.devtrack.backend.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public RegisterResponse register(RegisterRequest request) {

        String email = request.getEmail().trim().toLowerCase();

        
        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email is already registered");
        }

       
        User user = new User();

        user.setName(request.getName().trim());
        user.setEmail(email);

        
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        
        user.setRole(Role.USER);

        
        user.setEnabled(true);

        
        User savedUser = userRepository.save(user);

       
        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole(),
                savedUser.getCreatedAt()
        );
    }
}