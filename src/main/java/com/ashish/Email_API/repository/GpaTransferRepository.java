package com.ashish.Email_API.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class GpaTransferRepository {

    private Connection connection;

    public GpaTransferRepository(Connection connection) {
        this.connection = connection;
    }

    public String transferGPA(int senderID, int receiverID, double amount) {
        if (amount <= 0) {
            return "Error: Transfer amount must be positive.";
        }

        double senderGPA = 0;
        double receiverGPA = 0;

        try {
            PreparedStatement checkStudents = connection.prepareStatement("SELECT GPA FROM estudiante WHERE ID = ? OR ID = ?");
            checkStudents.setInt(1, senderID);
            checkStudents.setInt(2, receiverID);
            ResultSet resultSet = checkStudents.executeQuery();

            if (resultSet.next()) {
                senderGPA = resultSet.getDouble("GPA");
                if (resultSet.next()) {
                    receiverGPA = resultSet.getDouble("GPA");
                } else {
                    return "Error: One or both student IDs do not exist.";
                }
            } else {
                return "Error: One or both student IDs do not exist.";
            }

            if (senderGPA < amount) {
                return "Error: Insufficient GPA points for transfer.";
            }

            connection.setAutoCommit(false);
            PreparedStatement updateSender = connection.prepareStatement("UPDATE estudiante SET GPA = GPA - ? WHERE ID = ?");
            updateSender.setDouble(1, amount);
            updateSender.setInt(2, senderID);
            updateSender.executeUpdate();

            PreparedStatement updateReceiver = connection.prepareStatement("UPDATE estudiante SET GPA = GPA + ? WHERE ID = ?");
            updateReceiver.setDouble(1, amount);
            updateReceiver.setInt(2, receiverID);
            updateReceiver.executeUpdate();

            connection.commit();
            logTransfer(senderID, receiverID, amount);
            return "Success: GPA points transferred.";

        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException rollbackEx) {
                return "Error: Transaction rollback failed.";
            }
            return "Error: " + e.getMessage();
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                return "Error: Unable to reset auto-commit.";
            }
        }
    }

    private void logTransfer(int senderID, int receiverID, double amount) {
        // Implement logging logic here
    }
}