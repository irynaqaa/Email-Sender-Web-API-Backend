package com.ashish.Email_API.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.concurrent.TimeUnit;

public class TimeTrackingRepository {
    private Connection connection;

    public TimeTrackingRepository(Connection connection) {
        this.connection = connection;
    }

    public void logInitialTime(Timestamp initialTime) {
        String query = "INSERT INTO time_logs (initial_time) VALUES (?)";
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setTimestamp(1, initialTime);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            handleError(e);
        }
    }

    public void logFinalTime(Timestamp finalTime) {
        String query = "UPDATE time_logs SET final_time = ? WHERE id = (SELECT MAX(id) FROM time_logs)";
        try (PreparedStatement pstmt = connection.prepareStatement(query)) {
            pstmt.setTimestamp(1, finalTime);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            handleError(e);
        }
    }

    public long calculateElapsedTime(Timestamp initialTime, Timestamp finalTime) {
        return finalTime.getTime() - initialTime.getTime();
    }

    public void manageTransaction() {
        try {
            connection.setAutoCommit(false);
            // Perform database operations
            connection.commit();
        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException rollbackEx) {
                handleError(rollbackEx);
            }
            handleError(e);
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                handleError(e);
            }
        }
    }

    public void handleError(Exception e) {
        System.err.println("Error: " + e.getMessage());
    }

    public void logTimeTracking() {
        Timestamp initialTime = new Timestamp(System.currentTimeMillis());
        logInitialTime(initialTime);
        System.out.println("Initial Time: " + initialTime);
        try {
            TimeUnit.SECONDS.sleep(10);
        } catch (InterruptedException e) {
            handleError(e);
        }
        Timestamp finalTime = new Timestamp(System.currentTimeMillis());
        logFinalTime(finalTime);
        System.out.println("Final Time: " + finalTime);
        long elapsedTime = calculateElapsedTime(initialTime, finalTime);
        System.out.println("Elapsed Time: " + elapsedTime + " milliseconds");
    }
}