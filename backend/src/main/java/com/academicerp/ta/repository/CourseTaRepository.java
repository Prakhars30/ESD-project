package com.academicerp.ta.repository;

import com.academicerp.ta.entity.CourseTa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseTaRepository extends JpaRepository<CourseTa, Integer> {

    boolean existsByCourse_IdAndStudent_Id(Integer courseId, Integer studentId);

    long countByStudent_Id(Integer studentId);

    List<CourseTa> findByCourse_IdInOrderByCourse_CourseCodeAsc(List<Integer> courseIds);

    List<CourseTa> findAllByOrderByCourse_CourseCodeAsc();
}
