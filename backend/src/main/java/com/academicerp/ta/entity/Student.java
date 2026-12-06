package com.academicerp.ta.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Integer id;

    @Column(name = "roll_number", nullable = false, unique = true)
    private String rollNumber;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "photograph_path")
    private String photographPath;

    @Column(name = "cgpa")
    private BigDecimal cgpa;

    @Column(name = "graduation_year")
    private Integer graduationYear;

    protected Student() {
    }

    public String getFullName() {
        return lastName == null ? firstName : firstName + " " + lastName;
    }

    public Integer getId() { return id; }
    public String getRollNumber() { return rollNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPhotographPath() { return photographPath; }
    public BigDecimal getCgpa() { return cgpa; }
    public Integer getGraduationYear() { return graduationYear; }
}
