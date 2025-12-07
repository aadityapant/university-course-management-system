package com.aditya.student.course.portal.controller;

import com.aditya.student.course.portal.dto.course.CourseResponse;
import com.aditya.student.course.portal.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")


public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Get all courses for a given account (institute)
    // Example: GET /api/courses?accountId=1
    @GetMapping
    public ResponseEntity<List<CourseResponse>> getCoursesByAccount(
            @RequestParam("accountId") Long accountId) {

        List<CourseResponse> courses = courseService.getCoursesByAccount(accountId);
        return ResponseEntity.ok(courses);
    }

    // @GetMapping("/all")
    // public ResponseEntity<List<CourseResponse>> getAllCourses(
    //         @RequestParam("accountId") Long accountId) {

    //     List<CourseResponse> courses = courseService.getCoursesByAccount(accountId);
    //     return ResponseEntity.ok(courses);
    // }
}
