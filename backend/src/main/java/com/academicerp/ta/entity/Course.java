package com.academicerp.ta.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Integer id;

    @Column(name = "course_code", nullable = false, unique = true)
    private String courseCode;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "year")
    private Integer year;

    @Column(name = "term")
    private String term;

    @Column(name = "credits", nullable = false)
    private Integer credits;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    protected Course() {
    }

    public Integer getId() { return id; }
    public String getCourseCode() { return courseCode; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public Integer getYear() { return year; }
    public String getTerm() { return term; }
    public Integer getCredits() { return credits; }
    public Integer getCapacity() { return capacity; }
}
