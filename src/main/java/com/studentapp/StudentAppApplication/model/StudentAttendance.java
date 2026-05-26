package com.studentapp.StudentAppApplication.model;

import lombok.Data;

@Data
public class StudentAttendance {
    private String studentName;
    private String rollNumber;
    private String statusText;  

    // Getters and Setters
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRollNumber() { return rollNumber; }
    public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }

    public String getStatusText() { return statusText; }
    public void setStatusText(String statusText) { this.statusText = statusText; }
}
