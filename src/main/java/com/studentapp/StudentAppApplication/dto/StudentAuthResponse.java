package com.studentapp.StudentAppApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentAuthResponse {
    private String token;
    private Long studentId;
}