
package com.studentapp.StudentAppApplication.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.time.LocalDate;

@Data
public class StudentDTO {
    private String name;
    private String rollNumber;
    private int year;
    private String department;
    private String section;
    private String phonenumber;
    private String parentPhoneNumber;
}