package com.academicerp.ta.dto;

import com.academicerp.ta.entity.CourseTa;

public record TaDto(Integer id,
                    Integer courseId, String courseCode, String courseName,
                    Integer studentId, String rollNumber, String studentName,
                    String studentEmail) {

    public static TaDto from(CourseTa ta) {
        return new TaDto(
                ta.getId(),
                ta.getCourse().getId(), ta.getCourse().getCourseCode(), ta.getCourse().getName(),
                ta.getStudent().getId(), ta.getStudent().getRollNumber(),
                ta.getStudent().getFullName(), ta.getStudent().getEmail());
    }
}
