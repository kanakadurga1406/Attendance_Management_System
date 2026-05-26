package com.studentapp.StudentAppApplication.service;

import com.studentapp.StudentAppApplication.model.StudentAttendance;
import com.studentapp.StudentAppApplication.model.StudentAttendanceRequest;
import com.studentapp.StudentAppApplication.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository repository;

    public void takeAttendance(StudentAttendanceRequest request) {
        if (request == null || request.getBranch() == null || request.getYear() == null || request.getSection() == null) {
            throw new IllegalArgumentException("Invalid attendance request");
        }

        String tableName = "attendance_" + request.getBranch().toLowerCase()
                         + "_" + request.getYear().toLowerCase()
                         + "_" + request.getSection().toLowerCase();

        repository.createTableIfNotExists(tableName);

        if (request.getStudents() != null) {
            for (StudentAttendance student : request.getStudents()) {
                if (student != null) {
                    repository.saveAttendance(tableName, request.getTeacherName(),request.getHour(), request.getDate(), student);
                }
            }
        }
    }

    public List<Map<String, Object>> getDailySectionAttendance(String branch, String year, String section, String date) {
        validateParameters(branch, year, section);
        String table = "attendance_" + branch.toLowerCase() + "_" + year + "_" + section.toLowerCase();
        return repository.getDailyAttendanceForSection(table, date);
    }

    public List<Map<String, Object>> getMonthlySectionAttendance(String branch, String year, String section, String month) {
        validateParameters(branch, year, section);
        String table = "attendance_" + branch.toLowerCase() + "_" + year + "_" + section.toLowerCase();
        return repository.getMonthlyAttendanceForSection(table, month);
    }

    public List<Map<String, Object>> getDailyStudentAttendance(String branch, String year, String section, String rollNumber, String date) {
        validateParameters(branch, year, section);
        if (rollNumber == null || rollNumber.isEmpty()) {
            throw new IllegalArgumentException("Roll number cannot be empty");
        }
        String table = "attendance_" + branch.toLowerCase() + "_" + year + "_" + section.toLowerCase();
        return repository.getDailyAttendanceForStudent(table, rollNumber, date);
    }

    public List<Map<String, Object>> getMonthlyStudentAttendance(String branch, String year, String section, String rollNumber, String month) {
        validateParameters(branch, year, section);
        if (rollNumber == null || rollNumber.isEmpty()) {
            throw new IllegalArgumentException("Roll number cannot be empty");
        }
        String table = "attendance_" + branch.toLowerCase() + "_" + year + "_" + section.toLowerCase();
        return repository.getMonthlyAttendanceForStudent(table, rollNumber, month);
    }

    public List<Map<String, Object>> getDailyBranchAttendance(String branch, String date) {
        if (branch == null || branch.isEmpty()) {
            throw new IllegalArgumentException("Branch cannot be empty");
        }
        List<String> tables = repository.getTablesForBranch(branch);
        return repository.getDailyAttendanceForBranch(tables, date);
    }

    public List<Map<String, Object>> getMonthlyBranchAttendance(String branch, String month) {
        if (branch == null || branch.isEmpty()) {
            throw new IllegalArgumentException("Branch cannot be empty");
        }
        List<String> tables = repository.getTablesForBranch(branch);
        return repository.getMonthlyAttendanceForBranch(tables, month);
    }

    private void validateParameters(String branch, String year, String section) {
        if (branch == null || branch.isEmpty()) {
            throw new IllegalArgumentException("Branch cannot be empty");
        }
        if (year == null || year.isEmpty()) {
            throw new IllegalArgumentException("Year cannot be empty");
        }
        if (section == null || section.isEmpty()) {
            throw new IllegalArgumentException("Section cannot be empty");
        }
    }
}