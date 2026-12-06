package com.academicerp.ta.dto;

import com.academicerp.ta.entity.Course;

public record CourseDto(Integer id, String courseCode, String name, String term, Integer year) {

    public static CourseDto from(Course c) {
        return new CourseDto(c.getId(), c.getCourseCode(), c.getName(), c.getTerm(), c.getYear());
    }
}
