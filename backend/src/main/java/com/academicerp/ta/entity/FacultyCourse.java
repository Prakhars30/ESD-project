package com.academicerp.ta.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "faculty_courses")
public class FacultyCourse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "faculty", nullable = false)
    private Employee faculty;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    protected FacultyCourse() {
    }

    public Integer getId() { return id; }
    public Employee getFaculty() { return faculty; }
    public Course getCourse() { return course; }
}
