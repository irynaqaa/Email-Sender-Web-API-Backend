package com.ashish.Email_API.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class NumberRepository {
    private Connection connection;

    public NumberRepository() {
        try {
            connection = DriverManager.getConnection("jdbc:your_database_url", "username", "password");
        } catch (SQLException e) {
            logError(e);
        }
    }

    public void insertIntegers() {
        for (int current_integer = 0; current_integer <= 5; current_integer++) {
            beginTransaction();
            try {
                insertIntoNumbert(current_integer);
                if (current_integer % 2 == 0) {
                    commitTransaction();
                } else {
                    rollbackTransaction();
                }
            } catch (Exception e) {
                rollbackTransaction();
                logError(e);
            }
        }
    }

    public List<Integer> getAllNumbers() {
        return queryDatabase("SELECT * FROM numbert");
    }

    private void beginTransaction() {
        try {
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            logError(e);
        }
    }

    private void commitTransaction() {
        try {
            connection.commit();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            logError(e);
        }
    }

    private void rollbackTransaction() {
        try {
            connection.rollback();
            connection.setAutoCommit(true);
        } catch (SQLException e) {
            logError(e);
        }
    }

    private void insertIntoNumbert(int value) {
        String sql = "INSERT INTO numbert (number) VALUES (?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, value);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            logError(e);
        }
    }

    private List<Integer> queryDatabase(String query) {
        List<Integer> numbers = new ArrayList<>();
        try (PreparedStatement pstmt = connection.prepareStatement(query);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                numbers.add(rs.getInt("number"));
            }
        } catch (SQLException e) {
            logError(e);
        }
        return numbers;
    }

    private void logError(Exception e) {
        e.printStackTrace();
    }
}