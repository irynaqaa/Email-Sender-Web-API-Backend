package com.ashish.Email_API.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TransactionTestRepository {
    private Connection connection;

    public TransactionTestRepository() {
        try {
            connection = DriverManager.getConnection("jdbc:your_database_url", "username", "password");
        } catch (SQLException e) {
            throw new RuntimeException("Failed to connect to the database", e);
        }
    }

    public List<Integer> executeTransactionTest() {
        if (!tableExists("numbert")) {
            throw new RuntimeException("Table numbert does not exist");
        }
        List<Integer> results = new ArrayList<>();
        for (int currentInteger = 0; currentInteger <= 5; currentInteger++) {
            beginTransaction();
            try {
                insertIntoNumbert(currentInteger);
                if (currentInteger % 2 == 0) {
                    commitTransaction();
                } else {
                    rollbackTransaction();
                }
            } catch (Exception e) {
                rollbackTransaction();
                logError(e);
            }
        }
        results = retrieveAllFromNumbert();
        return results;
    }

    private boolean tableExists(String tableName) {
        try (PreparedStatement stmt = connection.prepareStatement("SELECT COUNT(*) FROM information_schema.tables WHERE table_name = ?")) {
            stmt.setString(1, tableName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            logError(e);
        }
        return false;
    }

    private void beginTransaction() {
        try {
            connection.setAutoCommit(false);
        } catch (SQLException e) {
            logError(e);
        }
    }

    private void insertIntoNumbert(int number) {
        try (PreparedStatement stmt = connection.prepareStatement("INSERT INTO numbert (number) VALUES (?)")) {
            stmt.setInt(1, number);
            stmt.executeUpdate();
        } catch (SQLException e) {
            logError(e);
            throw new RuntimeException("Insert failed", e);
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

    private List<Integer> retrieveAllFromNumbert() {
        List<Integer> numbers = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement("SELECT number FROM numbert")) {
            ResultSet rs = stmt.executeQuery();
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