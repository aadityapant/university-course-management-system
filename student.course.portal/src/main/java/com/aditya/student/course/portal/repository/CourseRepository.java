package com.aditya.student.course.portal.repository;

import com.aditya.student.course.portal.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course, Long> {

    // all courses for a given account (institute)
    List<Course> findByAccount_Id(Long accountId);

    // often useful for APIs: lookup by courseCode like "CSE101"
    Optional<Course> findByCourseCode(String courseCode);
}
