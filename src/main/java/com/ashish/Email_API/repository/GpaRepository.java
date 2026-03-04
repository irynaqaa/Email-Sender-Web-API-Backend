package com.ashish.Email_API.repository;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;

public class GpaRepository {
    private DataSource dataSource;

    public GpaRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<BigDecimal> fetchGpas() {
        List<BigDecimal> gpas = new ArrayList<>();
        try (Connection connection = dataSource.getConnection()) {
            String query = "SELECT promedio FROM estudiante";
            try (PreparedStatement statement = connection.prepareStatement(query);
                 ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    gpas.add(resultSet.getBigDecimal("promedio"));
                }
            }
        } catch (SQLException e) {
            logError(e);
        }
        return gpas;
    }

    private void logError(SQLException e) {
        // Implementation to log SQL errors
    }
}