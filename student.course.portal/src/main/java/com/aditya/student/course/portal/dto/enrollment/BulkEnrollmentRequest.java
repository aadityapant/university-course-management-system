package com.aditya.student.course.portal.dto.enrollment;

import lombok.Data;
import java.util.List;

@Data
public class BulkEnrollmentRequest {
    private Long userId;
    private List<Long> courseIds;
}
