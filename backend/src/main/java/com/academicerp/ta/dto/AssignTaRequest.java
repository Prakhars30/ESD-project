package com.academicerp.ta.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AssignTaRequest(
        @NotNull(message = "Please select a course")
        @Positive(message = "Course id must be a positive number")
        Integer courseId,

        @NotNull(message = "Please select a student")
        @Positive(message = "Student id must be a positive number")
        Integer studentId) {
}
