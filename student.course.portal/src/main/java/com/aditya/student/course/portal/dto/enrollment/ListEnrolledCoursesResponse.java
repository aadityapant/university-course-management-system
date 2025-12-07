package com.aditya.student.course.portal.dto.enrollment;

import lombok.Data;
import java.util.List;

@Data
public class ListEnrolledCoursesResponse {
    private Long userId;
    private List<Long> courseIds;
}
