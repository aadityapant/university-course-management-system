package com.aditya.student.course.portal.dto.enrollment;

import java.util.List;

import com.aditya.student.course.portal.dto.course.CourseResponse;

import lombok.Data;

@Data
public class BulkEnrollmentResult {
    private List<CourseResponse> successCourseIds;
    private List<FailedCourse> failedCourses;
}
