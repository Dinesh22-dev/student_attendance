package com.student_attendance_system.student_attendance_management_system.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InstituteHasCourses {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    private Institute institute;

    @ManyToOne(fetch = FetchType.LAZY)
    private Courses course;

    @Column(nullable = false)
    private String code;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime endAt;

    private boolean isActive = true;
}
