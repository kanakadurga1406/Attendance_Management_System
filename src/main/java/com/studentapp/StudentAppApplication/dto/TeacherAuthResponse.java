package com.studentapp.StudentAppApplication.dto;


import lombok.Data;

@Data
public class TeacherAuthResponse {
    private String teacherToken;
    private Long teacherId;
    private String name;
    private String email;

    public TeacherAuthResponse(String teacherToken, Long teacherId, String name, String email) {
        this.teacherToken = teacherToken;
        this.teacherId = teacherId;
        this.name = name;
        this.email = email;
    }
}
