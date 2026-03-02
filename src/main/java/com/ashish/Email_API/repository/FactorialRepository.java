package com.ashish.Email_API.repository;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FactorialRepository {
    public BigInteger calculateFactorial(int inputInteger) {
        if (inputInteger < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        if (inputInteger == 0 || inputInteger == 1) {
            return BigInteger.ONE;
        }
        BigInteger result = BigInteger.ONE;
        for (int i = inputInteger; i > 1; i--) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        try {
            storeFactorialResult(inputInteger, result);
        } catch (SQLException e) {
            return new BigInteger("-1");
        }
        return result;
    }

    private void storeFactorialResult(int inputInteger, BigInteger result) throws SQLException {
        String url = "jdbc:your_database_url";
        String user = "your_database_user";
        String password = "your_database_password";
        try (Connection connection = DriverManager.getConnection(url, user, password);
             PreparedStatement statement = connection.prepareStatement("INSERT INTO factorial_results (input_integer, result) VALUES (?, ?)")) {
            statement.setInt(1, inputInteger);
            statement.setString(2, result.toString());
            statement.executeUpdate();
        }
    }
}