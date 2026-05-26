package com.studentapp.StudentAppApplication.controller;

import com.studentapp.StudentAppApplication.model.StudentAttendanceRequest;
import com.studentapp.StudentAppApplication.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/take")
    public String takeAttendance(@RequestBody StudentAttendanceRequest request) {
        attendanceService.takeAttendance(request);
        return "Attendance saved for section: " +
               request.getBranch() + "-" +
               request.getYear() + "-" +
               request.getSection();
    }

    @GetMapping("/daily/section")
    public List<Map<String, Object>> getDailySectionAttendance(
            @RequestParam String branch,
            @RequestParam String year,
            @RequestParam String section,
            @RequestParam String date) {
        return attendanceService.getDailySectionAttendance(branch, year, section, date);
    }

    @GetMapping("/daily/student")
    public List<Map<String, Object>> getDailyStudentAttendance(
            @RequestParam String branch,
            @RequestParam String year,
            @RequestParam String section,
            @RequestParam String rollNumber,
            @RequestParam String date) {
        return attendanceService.getDailyStudentAttendance(branch, year, section, rollNumber, date);
    }

    @GetMapping("/monthly/section")
    public List<Map<String, Object>> getMonthlySectionAttendance(
            @RequestParam String branch,
            @RequestParam String year,
            @RequestParam String section,
            @RequestParam String month) {
        return attendanceService.getMonthlySectionAttendance(branch, year, section, month);
    }

    @GetMapping("/monthly/student")
    public List<Map<String, Object>> getMonthlyStudentAttendance(
            @RequestParam String branch,
            @RequestParam String year,
            @RequestParam String section,
            @RequestParam String rollNumber,
            @RequestParam String month) {
        return attendanceService.getMonthlyStudentAttendance(branch, year, section, rollNumber, month);
    }

    @GetMapping("/daily/branch")
    public List<Map<String, Object>> getDailyBranchAttendance(
            @RequestParam String branch,
            @RequestParam String date) {
        return attendanceService.getDailyBranchAttendance(branch, date);
    }

    @GetMapping("/monthly/branch")
    public List<Map<String, Object>> getMonthlyBranchAttendance(
            @RequestParam String branch,
            @RequestParam String month) {
        return attendanceService.getMonthlyBranchAttendance(branch, month);
    }
}