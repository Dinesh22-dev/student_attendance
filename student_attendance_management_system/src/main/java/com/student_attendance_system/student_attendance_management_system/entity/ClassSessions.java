package com.student_attendance_system.student_attendance_management_system.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClassSessions {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    private InstitueHasCourseHasTeachers institueHasCourseHasTeachers;

    @ManyToOne
    private InstituteHasCourseHasSubject instituteHasCourseHasSubject;

    private LocalDateTime sessionDate;

    private String teacherBluetoothCode;

    private Double latitude;

    private Double longitude;

    private int classRadiusInMeters;

    private int classStrength;
    
}
