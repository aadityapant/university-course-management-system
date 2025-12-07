package com.aditya.student.course.portal.dto.course;

import lombok.Data;

@Data
public class CourseResponse {
    private Long id;
    private String courseCode;
    private String name;
    private String description;
    private Integer maxEnrollment;
    private Integer creditHours;
    private String instituteName;
}
