package com.student_attendance_system.student_attendance_management_system.entity;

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
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;

    private String registrationId;

    private String email;

    private String phoneNumber;

    private String password;

    @ManyToOne(fetch = FetchType.LAZY)
    private InstituteHasCourses instituteHasCourses;

    private String deviceCode;

    private String batch;

    private Boolean isActive;
    
}
