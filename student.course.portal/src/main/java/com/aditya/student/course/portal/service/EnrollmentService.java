package com.aditya.student.course.portal.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aditya.student.course.portal.dto.course.CourseResponse;
import com.aditya.student.course.portal.dto.enrollment.BulkEnrollmentRequest;
import com.aditya.student.course.portal.dto.enrollment.BulkEnrollmentResult;
import com.aditya.student.course.portal.dto.enrollment.FailedCourse;
import com.aditya.student.course.portal.entity.Course;
import com.aditya.student.course.portal.entity.Enrollment;
import com.aditya.student.course.portal.entity.User;
import com.aditya.student.course.portal.repository.CourseRepository;
import com.aditya.student.course.portal.repository.EnrollmentRepository;
import com.aditya.student.course.portal.repository.UserRepository;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             UserRepository userRepository,
                             CourseRepository courseRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional
    public BulkEnrollmentResult bulkEnroll(BulkEnrollmentRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        List<CourseResponse> success = new ArrayList<>();
        List<FailedCourse> failed = new ArrayList<>();

        for (Long courseId : request.getCourseIds()) {

            Course course = courseRepository.findById(courseId)
                    .orElseThrow(() -> new IllegalArgumentException("Course not found"));

            // Duplicate check
            boolean exists = enrollmentRepository
                    .findByUser_IdAndCourse_Id(user.getId(), course.getId())
                    .isPresent();

            if (exists) {
                FailedCourse fc = new FailedCourse();
                CourseResponse fCourse = new CourseResponse();
                fCourse.setName(course.getName());
                fCourse.setCourseCode(course.getCourseCode());
                fc.setCourse(fCourse);
                fc.setReason("Already enrolled");
                failed.add(fc);
                continue;
            }

            // Capacity check
            int activeCount = enrollmentRepository.countByCourse_IdAndStatus(courseId, "ACTIVE");
            if (activeCount >= course.getMaxEnrollment()) {
                FailedCourse fc = new FailedCourse();
                CourseResponse fCourse = new CourseResponse();
                fCourse.setName(course.getName());
                fCourse.setCourseCode(course.getCourseCode());
                fc.setCourse(fCourse);
                fc.setReason("Course is full");
                failed.add(fc);
                continue;
            }

            Enrollment e = new Enrollment();
            e.setUser(user);
            e.setCourse(course);
            e.setRole("STUDENT");
            e.setStatus("ACTIVE");

            enrollmentRepository.save(e);

            CourseResponse sCourse = new CourseResponse();
            sCourse.setCourseCode(course.getCourseCode());
            sCourse.setName(course.getName());
            success.add(sCourse);
        }

        BulkEnrollmentResult result = new BulkEnrollmentResult();
        result.setSuccessCourseIds(success);
        result.setFailedCourses(failed);

        return result;
    }

    public List<CourseResponse> getUserCourses(long userId, String status){
        List<Enrollment> data = enrollmentRepository.findByUser_IdAndStatus(userId, status);

        List<CourseResponse> response = new ArrayList<>();

        for(Enrollment value: data){
            CourseResponse entry = new CourseResponse();
            entry.setCourseCode(value.getCourse().getCourseCode());
            entry.setCreditHours(value.getCourse().getCreditHours());
            entry.setDescription(value.getCourse().getDescription());
            entry.setId(value.getCourse().getId());
            entry.setInstituteName(value.getCourse().getAccount().getName());
            entry.setName(value.getCourse().getName());
            response.add(entry);
        }
        return response;
    }

    @Transactional
    public boolean deleteUserCourses(Long userId, Long courseId){
        enrollmentRepository.deleteByUser_IdAndCourse_Id(userId, courseId);
        return true;
    }
}
