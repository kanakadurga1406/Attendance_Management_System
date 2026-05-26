package com.studentapp.StudentAppApplication.repository;

import com.studentapp.StudentAppApplication.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByRollNumber(String rollNumber);
    List<Student> findByDepartmentAndYearAndSection(String department, int year, String section);
}
