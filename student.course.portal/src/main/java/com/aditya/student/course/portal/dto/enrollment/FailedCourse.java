package com.aditya.student.course.portal.dto.enrollment;

import com.aditya.student.course.portal.dto.course.CourseResponse;

import lombok.Data;

@Data
public class FailedCourse {
    private CourseResponse course;
    private String reason;
}
