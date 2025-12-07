package com.aditya.student.course.portal.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aditya.student.course.portal.entity.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByUser_IdAndStatus(Long userId, String status);

    List<Enrollment> findByCourse_IdAndStatus(Long courseId, String status);

    Optional<Enrollment> findByUser_IdAndCourse_Id(Long userId, Long courseId);

    int countByCourse_IdAndStatus(Long courseId, String status);

    void deleteByUser_IdAndCourse_Id(Long userId, Long courseId);

}
