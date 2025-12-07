package com.aditya.student.course.portal.repository;

import com.aditya.student.course.portal.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    // handy if you want to look up by institute code like "ASU-SC"
    Optional<Account> findByCode(String code);
}
