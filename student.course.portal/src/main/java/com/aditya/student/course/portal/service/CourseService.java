package com.aditya.student.course.portal.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.aditya.student.course.portal.dto.course.CourseResponse;
import com.aditya.student.course.portal.entity.Course;
import com.aditya.student.course.portal.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<CourseResponse> getCoursesByAccount(Long accountId) {
        List<Course> courses = courseRepository.findByAccount_Id(accountId);

        return courses.stream().map(c -> {
            CourseResponse resp = new CourseResponse();
            resp.setId(c.getId());
            resp.setCourseCode(c.getCourseCode());
            resp.setName(c.getName());
            resp.setDescription(c.getDescription());
            resp.setMaxEnrollment(c.getMaxEnrollment());
            resp.setCreditHours(c.getCreditHours());
            resp.setInstituteName(c.getAccount().getName());
            return resp;
        }).collect(Collectors.toList());
    }
}
