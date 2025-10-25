package com.student_attendance_system.student_attendance_management_system.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class InstituteHasCourseHasSubject {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    private InstituteHasCourses instituteHasCourses;

    @ManyToOne(fetch = FetchType.LAZY)
    private Subjects subject;

    private String subjectCode;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime endAt;

    private boolean isActive = true;
    
}
