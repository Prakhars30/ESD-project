package com.academicerp.ta.repository;

import com.academicerp.ta.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    Optional<Employee> findByEmailIgnoreCase(String email);

    // Used at login: is this Gmail an employee of the given department?
    boolean existsByEmailIgnoreCaseAndDepartment_Name(String email, String departmentName);
}
