package com.academicerp.ta.dto;

import com.academicerp.ta.entity.Student;

public record StudentDto(Integer id, String rollNumber, String name, String email) {

    public static StudentDto from(Student s) {
        return new StudentDto(s.getId(), s.getRollNumber(), s.getFullName(), s.getEmail());
    }
}
