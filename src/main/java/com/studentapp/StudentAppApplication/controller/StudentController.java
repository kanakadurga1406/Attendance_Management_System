package com.studentapp.StudentAppApplication.controller;

import com.studentapp.StudentAppApplication.dto.AuthResponse;
import com.studentapp.StudentAppApplication.dto.StudentLoginDTO;
import com.studentapp.StudentAppApplication.dto.StudentDTO;
import com.studentapp.StudentAppApplication.model.Student;
import com.studentapp.StudentAppApplication.security.StudentJwtFilter;
import com.studentapp.StudentAppApplication.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody StudentDTO studentDTO) {
        Student student = studentService.registerStudent(studentDTO);
        return ResponseEntity.ok("Student registered successfully in " + student.getDepartment() + " department");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody StudentLoginDTO loginDTO) {
        AuthResponse response = studentService.login(loginDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<?> getLoggedInStudent(HttpServletRequest request) {
        Student student = (Student) request.getAttribute(StudentJwtFilter.STUDENT_ATTRIBUTE);
        if (student == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        return ResponseEntity.ok(student);
    }

    @GetMapping("/by-branch-year-section")
    public ResponseEntity<List<Student>> getStudentsByDepartmentYearAndSection(
            @RequestParam String department,
            @RequestParam int year,
            @RequestParam String section) {
        return ResponseEntity.ok(studentService.getStudentsByDepartmentYearAndSection(department, year, section));
    }
}