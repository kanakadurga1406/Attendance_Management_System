package com.studentapp.StudentAppApplication.controller;

import com.studentapp.StudentAppApplication.dto.TeacherAuthResponse;
import com.studentapp.StudentAppApplication.dto.LoginDTO;
import com.studentapp.StudentAppApplication.dto.TeacherDTO;
import com.studentapp.StudentAppApplication.model.Teacher;
import com.studentapp.StudentAppApplication.security.TeacherJwtFilter;
import com.studentapp.StudentAppApplication.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody TeacherDTO teacherDTO) {
        Teacher teacher = teacherService.registerTeacher(teacherDTO);
        return ResponseEntity.ok("Teacher registered successfully with ID: " + teacher.getId());
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        TeacherAuthResponse response = teacherService.login(loginDTO);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<?> getLoggedInTeacher(HttpServletRequest request) {
        Teacher teacher = (Teacher) request.getAttribute(TeacherJwtFilter.TEACHER_ATTRIBUTE);
        if (teacher == null) {
            return ResponseEntity.status(401).body("Unauthorized");
        }
        teacher.setPassword(null); // Hide password
        return ResponseEntity.ok(teacher);
    }
}