package com.aditya.student.course.portal.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // e.g. "CSE101"
    @Column(nullable = false, unique = true, length = 50)
    private String courseCode;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "text")
    private String description;

    @Column(nullable = false)
    private Integer maxEnrollment;

    @Column(nullable = false)
    private Integer creditHours;

    // Many courses belong to one Account (institute)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private Account account;

    // Optional field to track how many are enrolled
    @Column(nullable = true)
    private Integer currentEnrollment;
}
