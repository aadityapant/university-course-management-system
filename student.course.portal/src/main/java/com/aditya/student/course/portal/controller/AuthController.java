package com.aditya.student.course.portal.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.aditya.student.course.portal.dto.auth.LoginRequest;
import com.aditya.student.course.portal.dto.user.UserResponse;
import com.aditya.student.course.portal.service.AuthService;

import java.util.Map;

@RestController
@RequestMapping("/api")
// Uncomment when using Angular
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            UserResponse user = authService.login(request.getEmail(), request.getPassword());
            // System.out.println(user);
            return ResponseEntity.ok(user);
        } catch (IllegalArgumentException ex) {
            // invalid email/password combo
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", ex.getMessage()));
        } catch (Exception ex) {
            // any unexpected error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Something went wrong while logging in"));
        }
    }

    @GetMapping("/users/me")
    public ResponseEntity<String> me() {
        return ResponseEntity.ok("Session is active");
    }
}
