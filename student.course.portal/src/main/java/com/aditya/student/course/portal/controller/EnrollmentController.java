package com.aditya.student.course.portal.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.aditya.student.course.portal.dto.course.CourseResponse;
import com.aditya.student.course.portal.dto.enrollment.BulkEnrollmentRequest;
import com.aditya.student.course.portal.dto.enrollment.BulkEnrollmentResult;
import com.aditya.student.course.portal.dto.enrollment.DeleteEnrollment;
import com.aditya.student.course.portal.service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")

public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    // Bulk enroll a user into multiple courses
    // POST /api/enrollments/bulk
    @PostMapping("/bulk")
    public ResponseEntity<BulkEnrollmentResult> bulkEnroll(
            @RequestBody BulkEnrollmentRequest request) {

        BulkEnrollmentResult result = enrollmentService.bulkEnroll(request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/user/courses")
    public ResponseEntity<List<CourseResponse>> getUserCourses(@RequestParam("userId") Long userId){
        List<CourseResponse> response = enrollmentService.getUserCourses(userId, "ACTIVE");
        return ResponseEntity.ok(response);   
    }

    @DeleteMapping("/delete")
    public ResponseEntity<DeleteEnrollment> getUserCourses(@RequestParam("userId") Long userId, @RequestParam("courseId") Long courseId){
        enrollmentService.deleteUserCourses(userId, courseId);
        DeleteEnrollment response = new DeleteEnrollment();
        response.setUserId(userId);
        response.setCourseId(userId);
        response.setMessage("Enrollment Reversed");

        return ResponseEntity.ok(response);
    }
}
