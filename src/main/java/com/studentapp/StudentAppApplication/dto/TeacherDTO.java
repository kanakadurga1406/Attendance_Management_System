package com.studentapp.StudentAppApplication.dto;

import lombok.Data;

@Data
public class TeacherDTO {
    private String name;
    private String email;
    private String password;
    private String department;
    private String subject;
    private String phonenumber;
}