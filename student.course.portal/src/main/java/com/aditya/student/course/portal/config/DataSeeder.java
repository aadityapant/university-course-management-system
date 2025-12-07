package com.aditya.student.course.portal.config;

import com.aditya.student.course.portal.entity.Account;
import com.aditya.student.course.portal.entity.Course;
import com.aditya.student.course.portal.entity.Enrollment;
import com.aditya.student.course.portal.entity.User;
import com.aditya.student.course.portal.repository.AccountRepository;
import com.aditya.student.course.portal.repository.CourseRepository;
import com.aditya.student.course.portal.repository.EnrollmentRepository;
import com.aditya.student.course.portal.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataSeeder implements CommandLineRunner {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public DataSeeder(AccountRepository accountRepository,
                      UserRepository userRepository,
                      CourseRepository courseRepository,
                      EnrollmentRepository enrollmentRepository) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Seed only once – if accounts exist, assume data is already there
        if (accountRepository.count() > 0) {
            return;
        }

        // 2. Create an Account (institute)
        Account asu = new Account();
        asu.setName("Arizona State University - SoC");
        asu.setCode("ASU-SC");
        asu = accountRepository.save(asu);

        // 3. Create some Users
        User appAdmin = new User();
        appAdmin.setName("App Admin");
        appAdmin.setEmail("admin@app.com");
        // NOTE: for now, plain passwordHash – later replace with encoded hash
        appAdmin.setPasswordHash("admin123");
        appAdmin.setRole("APP_ADMIN");
        appAdmin.setAccount(asu);
        appAdmin = userRepository.save(appAdmin);

        User instAdmin = new User();
        instAdmin.setName("Institute Admin");
        instAdmin.setEmail("instadmin@asu.edu");
        instAdmin.setPasswordHash("inst123");
        instAdmin.setRole("INST_ADMIN");
        instAdmin.setAccount(asu);
        instAdmin = userRepository.save(instAdmin);

        User student = new User();
        student.setName("Test Student");
        student.setEmail("student@asu.edu");
        student.setPasswordHash("student123");
        student.setRole("STUDENT");
        student.setAccount(asu);
        student = userRepository.save(student);

        // 4. Create some Courses
        Course c1 = new Course();
        c1.setCourseCode("CSE101");
        c1.setName("Introduction to Computer Science");
        c1.setDescription("Basic programming and CS fundamentals.");
        c1.setMaxEnrollment(50);
        c1.setCreditHours(3);
        c1.setAccount(asu);
        c1 = courseRepository.save(c1);

        Course c2 = new Course();
        c2.setCourseCode("CSE201");
        c2.setName("Data Structures");
        c2.setDescription("Lists, trees, graphs, and algorithms.");
        c2.setMaxEnrollment(40);
        c2.setCreditHours(4);
        c2.setAccount(asu);
        c2 = courseRepository.save(c2);

        Course c3 = new Course();
        c3.setCourseCode("CSE301");
        c3.setName("Databases");
        c3.setDescription("Relational databases, SQL, and transactions.");
        c3.setMaxEnrollment(35);
        c3.setCreditHours(3);
        c3.setAccount(asu);
        c3 = courseRepository.save(c3);

        // 5. Optionally: enroll the student into a couple of courses
        Enrollment e1 = new Enrollment();
        e1.setUser(student);
        e1.setCourse(c1);
        e1.setRole("STUDENT");
        e1.setStatus("ACTIVE");
        enrollmentRepository.save(e1);

        Enrollment e2 = new Enrollment();
        e2.setUser(student);
        e2.setCourse(c2);
        e2.setRole("STUDENT");
        e2.setStatus("ACTIVE");
        enrollmentRepository.save(e2);

        System.out.println("=== Seed data inserted: Account, Users, Courses, Enrollments ===");
    }
}
