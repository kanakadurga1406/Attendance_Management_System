package com.studentapp.StudentAppApplication.repository;

import com.studentapp.StudentAppApplication.model.StudentAttendance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
public class AttendanceRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void createTableIfNotExists(String tableName) {
        String sql = "CREATE TABLE IF NOT EXISTS " + tableName + " (" +
                "id INT AUTO_INCREMENT PRIMARY KEY," +
                "roll_number VARCHAR(50) NOT NULL," +
                "student_name VARCHAR(100) NOT NULL," +
                "date DATE NOT NULL," +
                "present_status VARCHAR(10) NOT NULL," +
                "teacher_name VARCHAR(100) NOT NULL," +
                "hour VARCHAR(100) NOT NULL," +
                "INDEX idx_roll_number (roll_number)," +
                "INDEX idx_date (date)" +
        
                ")";
        jdbcTemplate.execute(sql);
    }

    public void saveAttendance(String tableName, String teacherName, String hour,String date, StudentAttendance student) {
        String insertSQL = "INSERT INTO " + tableName + 
                         " (roll_number, student_name, date, present_status, teacher_name,hour) " +
                         "VALUES (?, ?, ?, ?, ?,?)";

        jdbcTemplate.update(insertSQL,
                student.getRollNumber(),
                student.getStudentName(),
                date,
                student.getStatusText(),
                teacherName,
                hour
        );
    }

    public List<Map<String, Object>> getDailyAttendanceForSection(String tableName, String date) {
        String sql = "SELECT roll_number, student_name, present_status FROM " + 
                    tableName + " WHERE date = ? ORDER BY roll_number";
        return jdbcTemplate.queryForList(sql, date);
    }

    public List<Map<String, Object>> getDailyAttendanceForStudent(String tableName, String rollNumber, String date) {
        String sql = "SELECT * FROM " + tableName + 
                    " WHERE roll_number = ? AND date = ?";
        return jdbcTemplate.queryForList(sql, rollNumber, date);
    }

    public List<Map<String, Object>> getMonthlyAttendanceForSection(String tableName, String month) {
        String sql = "SELECT roll_number, student_name, date, present_status FROM " + tableName +
                    " WHERE DATE_FORMAT(date, '%Y-%m') = ? ORDER BY date, roll_number";
        return jdbcTemplate.queryForList(sql, month);
    }

    public List<Map<String, Object>> getMonthlyAttendanceForStudent(String tableName, String rollNumber, String month) {
        String sql = "SELECT * FROM " + tableName +
                    " WHERE roll_number = ? AND DATE_FORMAT(date, '%Y-%m') = ? ORDER BY date";
        return jdbcTemplate.queryForList(sql, rollNumber, month);
    }

    public List<String> getTablesForBranch(String branch) {
        String prefix = "attendance_" + branch.toLowerCase() + "_";
        String sql = "SELECT table_name FROM information_schema.tables " +
                    "WHERE table_schema = DATABASE() AND table_name LIKE ?";
        return jdbcTemplate.queryForList(sql, new Object[]{prefix + "%"}, String.class);
    }

    public List<Map<String, Object>> getDailyAttendanceForBranch(List<String> tables, String date) {
        List<Map<String, Object>> all = new ArrayList<>();
        for (String table : tables) {
            String sql = "SELECT ? as table_name, roll_number, student_name, date, present_status, teacher_name " +
                        "FROM " + table + " WHERE date = ?";
            all.addAll(jdbcTemplate.queryForList(sql, table, date));
        }
        return all;
    }

    public List<Map<String, Object>> getMonthlyAttendanceForBranch(List<String> tables, String month) {
        List<Map<String, Object>> all = new ArrayList<>();
        for (String table : tables) {
            String sql = "SELECT ? as table_name, roll_number, student_name, date, present_status, teacher_name " +
                        "FROM " + table + " WHERE DATE_FORMAT(date, '%Y-%m') = ?";
            all.addAll(jdbcTemplate.queryForList(sql, table, month));
        }
        return all;
    }
}