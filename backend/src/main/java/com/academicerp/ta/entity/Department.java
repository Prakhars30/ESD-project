package com.academicerp.ta.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "department_id")
    private Integer id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "capacity", nullable = false)
    private Integer capacity;

    protected Department() {
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Integer getCapacity() { return capacity; }
}
