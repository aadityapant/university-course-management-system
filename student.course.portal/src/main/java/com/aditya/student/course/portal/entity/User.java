package com.aditya.student.course.portal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    // Store a hashed password, not plain text
    @Column(nullable = false)
    private String passwordHash;

    // e.g. "APP_ADMIN", "INST_ADMIN", "STUDENT"
    @Column(nullable = false, length = 30)
    private String role;

    // Many users belong to one Account (institute)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    // Optional SIS (student info system) ID
    @Column(nullable = true, length = 100)
    private String sisId;
}
