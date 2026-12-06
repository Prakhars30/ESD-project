package com.academicerp.ta.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "course_ta")
public class CourseTa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    protected CourseTa() {
    }

    public CourseTa(Course course, Student student) {
        this.course = course;
        this.student = student;
    }

    public Integer getId() { return id; }
    public Course getCourse() { return course; }
    public Student getStudent() { return student; }
}
