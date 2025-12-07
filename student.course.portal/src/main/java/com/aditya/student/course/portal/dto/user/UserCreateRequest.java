package com.aditya.student.course.portal.dto.user;

import lombok.Data;

@Data
public class UserCreateRequest {
    private String name;
    private String email;
    private String password;    // plain password only in request
    private String role;
    private Long accountId;
}
