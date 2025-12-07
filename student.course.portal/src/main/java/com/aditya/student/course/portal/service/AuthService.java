package com.aditya.student.course.portal.service;

import com.aditya.student.course.portal.dto.user.UserResponse;
import com.aditya.student.course.portal.entity.User;
import com.aditya.student.course.portal.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse login(String email, String password) {
        if (email == null || password == null) {
            throw new IllegalArgumentException("Email and password are required");
        }

        // 1. Find user by email
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Email not registered"));
        // 2. Plain-text password compare (since you said no encryption)
        if (!password.equals(user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid password");
        }

        // 3. Build response DTO (adapt to your actual fields)
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setName(user.getName()); // or getName()
        response.setRole(user.getRole());  // if you have enum Role
        response.setAccountId(user.getAccount().getId());
        return response;
    }
}
