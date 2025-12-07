package com.aditya.student.course.portal.repository;

import com.aditya.student.course.portal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    // All users under a given Account (FUT IMPL)
    List<User> findByAccount_Id(Long accountId);
}
