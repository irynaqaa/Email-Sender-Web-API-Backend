package com.ashish.Email_API.repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.sql.DataSource;

public class PaymentTransactionRepository {
    private DataSource dataSource;

    public PaymentTransactionRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public String logPaymentTransaction(String firstName, String lastName, BigDecimal paymentAmount) {
        int counter = getNextTransactionCounter();
        LocalDateTime transactionDate = LocalDateTime.now();
        String logMessage = "Transaction " + counter + ": " + firstName + " " + lastName + " paid " + paymentAmount + " on " + transactionDate;

        try {
            insertIntoDatabase(counter, firstName, lastName, paymentAmount, transactionDate);
            log(logMessage);
            return "Transaction logged successfully";
        } catch (Exception e) {
            log("Error logging transaction: " + e.getMessage());
            return "Error logging transaction";
        }
    }

    private int getNextTransactionCounter() {
        String query = "SELECT COALESCE(MAX(Counter), 0) + 1 FROM PaymentTransaction";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query);
             ResultSet resultSet = statement.executeQuery()) {
            if (resultSet.next()) {
                return resultSet.getInt(1);
            }
        } catch (SQLException e) {
            log("Error retrieving transaction counter: " + e.getMessage());
        }
        return 1;
    }

    private void insertIntoDatabase(int counter, String firstName, String lastName, BigDecimal paymentAmount, LocalDateTime transactionDate) {
        String query = "INSERT INTO PaymentTransaction (Counter, FirstName, LastName, PaymentAmount, TransactionDate) VALUES (?, ?, ?, ?, ?)";
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, counter);
            statement.setString(2, firstName);
            statement.setString(3, lastName);
            statement.setBigDecimal(4, paymentAmount);
            statement.setObject(5, transactionDate);
            statement.executeUpdate();
        } catch (SQLException e) {
            log("Error inserting transaction into database: " + e.getMessage());
        }
    }

    private void log(String message) {
        // Implement logging logic here
    }
}