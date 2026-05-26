package com.studentapp.StudentAppApplication.service;

import com.studentapp.StudentAppApplication.dto.AuthResponse;
import com.studentapp.StudentAppApplication.dto.StudentDTO;
import com.studentapp.StudentAppApplication.dto.StudentLoginDTO;
import com.studentapp.StudentAppApplication.model.Student;
import com.studentapp.StudentAppApplication.repository.StudentRepository;
import com.studentapp.StudentAppApplication.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private JwtUtil jwtUtil;

    @Transactional
    public Student registerStudent(StudentDTO dto) {
        ensureBranchTableExists(dto.getDepartment());

        Student student = new Student();
        student.setName(dto.getName());
        student.setRollNumber(dto.getRollNumber());
        student.setYear(dto.getYear());
        student.setDepartment(dto.getDepartment());
        student.setSection(dto.getSection());
        student.setPhonenumber(dto.getPhonenumber());
        student.setParentPhoneNumber(dto.getParentPhoneNumber());

        Student savedStudent = studentRepository.save(student);
        insertIntoBranchTable(savedStudent);

        return savedStudent;
    }

    private void ensureBranchTableExists(String department) {
        String tableName = "students_" + department.toLowerCase().replaceAll("\\s+", "_");
        jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS " + tableName + " (" +
                "id BIGINT PRIMARY KEY, " +
                "name VARCHAR(255), " +
                "rollNumber VARCHAR(255), " +
                "year INT, " +
                "section VARCHAR(10), " +
                "phonenumber VARCHAR(20), " +
                "parentPhoneNumber VARCHAR(20), " +
                "FOREIGN KEY (id) REFERENCES student(id))");
    }

    private void insertIntoBranchTable(Student student) {
        String tableName = "students_" + student.getDepartment().toLowerCase().replaceAll("\\s+", "_");
        jdbcTemplate.update("INSERT INTO " + tableName +
                        " (id, name, rollNumber, year, section, phonenumber, parentPhoneNumber) VALUES (?, ?, ?, ?, ?, ?, ?)",
                student.getId(),
                student.getName(),
                student.getRollNumber(),
                student.getYear(),
                student.getSection(),
                student.getPhonenumber(),
                student.getParentPhoneNumber());
    }

    public AuthResponse login(StudentLoginDTO loginDTO) {
        Optional<Student> optionalStudent = studentRepository.findByRollNumber(loginDTO.getRollNumber());
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            if (student.getPhonenumber().equals(loginDTO.getPhonenumber())) {
                String token = jwtUtil.generateToken(student.getId());
                return new AuthResponse(token, student.getId());
            }
        }
        throw new RuntimeException("Invalid roll number or phone number");
    }

    public List<Student> getStudentsByDepartmentYearAndSection(String department, int year, String section) {
        return studentRepository.findByDepartmentAndYearAndSection(department, year, section);
    }
}