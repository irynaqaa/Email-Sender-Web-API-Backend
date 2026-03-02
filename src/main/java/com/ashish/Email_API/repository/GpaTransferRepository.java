package com.ashish.Email_API.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GpaTransferRepository {
    private Connection database;

    public GpaTransferRepository(Connection database) {
        this.database = database;
    }

    public String transferGPA(int sender_id, int receiver_id, double gpa_amount) {
        if (!isValidStudentId(sender_id)) {
            return "Error: Invalid sender ID";
        }
        if (!isValidStudentId(receiver_id)) {
            return "Error: Invalid receiver ID";
        }
        if (gpa_amount <= 0) {
            return "Error: GPA amount must be positive";
        }
        
        double current_sender_gpa = getCurrentGPA(sender_id);
        double current_receiver_gpa = getCurrentGPA(receiver_id);
        
        if (current_sender_gpa < gpa_amount) {
            return "Error: Insufficient GPA for transfer";
        }
        
        try {
            database.setAutoCommit(false);
            updateGPA(sender_id, current_sender_gpa - gpa_amount);
            updateGPA(receiver_id, current_receiver_gpa + gpa_amount);
            database.commit();
            return "Success: GPA transferred successfully";
        } catch (SQLException e) {
            try {
                database.rollback();
            } catch (SQLException rollbackEx) {
                return "Error: " + rollbackEx.getMessage();
            }
            return "Error: " + e.getMessage();
        } finally {
            try {
                database.setAutoCommit(true);
            } catch (SQLException e) {
                return "Error: " + e.getMessage();
            }
        }
    }

    private boolean isValidStudentId(int student_id) {
        // Implementation to check if student_id exists in the database
        return true; // Placeholder
    }

    private double getCurrentGPA(int student_id) {
        double gpa = 0.0;
        try {
            PreparedStatement stmt = database.prepareStatement("SELECT promedio FROM estudiante WHERE id_estudiante = ?");
            stmt.setInt(1, student_id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                gpa = rs.getDouble("promedio");
            }
        } catch (SQLException e) {
            // Handle exception
        }
        return gpa;
    }

    private void updateGPA(int student_id, double new_gpa) throws SQLException {
        PreparedStatement stmt = database.prepareStatement("UPDATE estudiante SET promedio = ? WHERE id_estudiante = ?");
        stmt.setDouble(1, new_gpa);
        stmt.setInt(2, student_id);
        stmt.executeUpdate();
    }
}