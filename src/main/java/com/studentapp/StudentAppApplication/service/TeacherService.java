package com.studentapp.StudentAppApplication.service;

import com.studentapp.StudentAppApplication.dto.TeacherAuthResponse;
import com.studentapp.StudentAppApplication.dto.LoginDTO;
import com.studentapp.StudentAppApplication.dto.TeacherDTO;
import com.studentapp.StudentAppApplication.model.Teacher;
import com.studentapp.StudentAppApplication.repository.TeacherRepository;
import com.studentapp.StudentAppApplication.security.TeacherJwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private TeacherJwtUtil teacherJwtUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Teacher registerTeacher(TeacherDTO dto) {
        Teacher teacher = new Teacher();
        teacher.setName(dto.getName());
        teacher.setEmail(dto.getEmail());
        teacher.setPassword(passwordEncoder.encode(dto.getPassword()));
        teacher.setDepartment(dto.getDepartment());
        teacher.setSubject(dto.getSubject());
        teacher.setPhonenumber(dto.getPhonenumber());
        teacher.setRole("TEACHER");
        return teacherRepository.save(teacher);
    }

    public TeacherAuthResponse login(LoginDTO loginDTO) {
        Optional<Teacher> optionalTeacher = teacherRepository.findByEmail(loginDTO.getEmail());
        if (optionalTeacher.isPresent()) {
            Teacher teacher = optionalTeacher.get();
            if (passwordEncoder.matches(loginDTO.getPassword(), teacher.getPassword())) {
                String token = teacherJwtUtil.generateTeacherToken(teacher.getId());
                return new TeacherAuthResponse(
                    token, 
                    teacher.getId(),
                    teacher.getName(),
                    teacher.getEmail()
                );
            }
        }
        throw new RuntimeException("Invalid email or password");
    }

    public Teacher getTeacherById(Long id) {
        return teacherRepository.findById(id).orElse(null);
    }
}