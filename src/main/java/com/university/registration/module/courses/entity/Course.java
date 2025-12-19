package com.university.registration.module.courses.entity;

import com.university.registration.common.entity.BaseEntity;
import jakarta.persistence.*;

import java.util.ArrayList;

@Entity
@Table(name = "courses")
public class Course extends BaseEntity {
    @Column(unique = true, nullable = false)
    private String courseCode;

    @Column(nullable = false)
    private String courseName;

    @Column(nullable = false)
    private Integer credits;

    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<CourseOffering> offerings = new ArrayList<>();

}