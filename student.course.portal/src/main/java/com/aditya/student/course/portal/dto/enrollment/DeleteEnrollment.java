package com.aditya.student.course.portal.dto.enrollment;
import lombok.Data;


@Data
public class DeleteEnrollment {
  Long courseId;
  Long userId;
  String message;
}
