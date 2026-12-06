package com.academicerp.ta.repository;

import com.academicerp.ta.entity.FacultyCourse;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacultyCourseRepository extends JpaRepository<FacultyCourse, Integer> {

    List<FacultyCourse> findByFaculty_IdOrderByCourse_CourseCodeAsc(Integer facultyId);

    boolean existsByFaculty_IdAndCourse_Id(Integer facultyId, Integer courseId);
}
