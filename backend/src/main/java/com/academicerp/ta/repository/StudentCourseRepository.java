package com.academicerp.ta.repository;

import com.academicerp.ta.entity.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentCourseRepository extends JpaRepository<StudentCourse, Integer> {

    boolean existsByStudent_IdAndCourse_Id(Integer studentId, Integer courseId);
}
