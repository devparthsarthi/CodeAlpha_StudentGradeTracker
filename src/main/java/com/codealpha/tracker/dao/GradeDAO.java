package com.codealpha.tracker.dao;

import com.codealpha.tracker.database.DBConnection;
import com.codealpha.tracker.model.Grade;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GradeDAO {
    public void addOrUpdateGrade(int studentId, String subject, double marks) throws SQLException {
        String sql = "INSERT INTO grades (student_id, subject, marks) VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE marks = VALUES(marks)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setString(2, subject);
            ps.setDouble(3, marks);
            ps.executeUpdate();
        }
    }

    public List<Grade> getGradesForStudent(int studentId) throws SQLException {
        List<Grade> grades = new ArrayList<>();
        String sql = "SELECT grade_id, student_id, subject, marks FROM grades " +
                "WHERE student_id = ? ORDER BY subject";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    grades.add(new Grade(rs.getInt("grade_id"), rs.getInt("student_id"),
                            rs.getString("subject"), rs.getDouble("marks")));
                }
            }
        }
        return grades;
    }

    public boolean deleteGrade(int gradeId) throws SQLException {
        String sql = "DELETE FROM grades WHERE grade_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, gradeId);
            return ps.executeUpdate() > 0;
        }
    }
}
