package com.academicerp.ta.repository;

import com.academicerp.ta.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    List<Student> findAllByOrderByRollNumberAsc();
}
