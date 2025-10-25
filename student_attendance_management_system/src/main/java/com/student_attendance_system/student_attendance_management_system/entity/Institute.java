package com.student_attendance_system.student_attendance_management_system.entity;

import java.util.Set;

import com.student_attendance_system.constant.InstituteLevel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor
public class Institute {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(unique = true, nullable = false)
    private String code;

    private String name;
    private String address;
    private String contactNumber;
    private String email;
    @Enumerated(EnumType.STRING)
    private InstituteLevel level;

    @ManyToOne(fetch = FetchType.LAZY)
    private Institute parent;

    @OneToMany(mappedBy = "institute")
    private Set<Institute> children;
}
