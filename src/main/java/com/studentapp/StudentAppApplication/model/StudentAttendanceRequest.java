package com.studentapp.StudentAppApplication.model;

import java.util.List;

import lombok.Data;
@Data
public class StudentAttendanceRequest {
    private String branch;
    private String year;
    private String section;
    private String teacherName;
    private String hour;
    private String date; // yyyy-MM-dd
    private List<StudentAttendance> students;

    // Getters and Setters
    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public String getTeacherName() { return teacherName; }
    public void setTeacherName(String teacherName) { this.teacherName = teacherName; }

    public String getHour() { return hour; }
    public void setHour(String hour) { this.hour = hour; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public List<StudentAttendance> getStudents() { return students; }
    public void setStudents(List<StudentAttendance> students) { this.students = students; }
}
