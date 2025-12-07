package com.aditya.student.course.portal.dto.auth;

import com.aditya.student.course.portal.dto.user.UserResponse;
import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private UserResponse user;
}
