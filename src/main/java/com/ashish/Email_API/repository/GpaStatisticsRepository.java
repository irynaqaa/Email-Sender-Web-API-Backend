package com.ashish.Email_API.repository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;

public class GpaStatisticsRepository {

    private Connection connection;

    public GpaStatisticsRepository(Connection connection) {
        this.connection = connection;
    }

    public Map<String, BigDecimal> getGpaStatistics() throws SQLException {
        if (!tableExists("estudiante")) {
            logError("Error: estudiante table does not exist.");
            throw new DataNotFoundException("Error: estudiante table does not exist.");
        }

        List<BigDecimal> gpaValues = queryDatabase("SELECT promedio FROM estudiante");
        if (gpaValues.isEmpty()) {
            throw new DataNotFoundException("Error: No GPA data available.");
        }

        BigDecimal minGPA = null;
        BigDecimal avgGPA = BigDecimal.ZERO;
        BigDecimal maxGPA = null;
        int gpaCount = 0;

        for (BigDecimal gpa : gpaValues) {
            if (minGPA == null || gpa.compareTo(minGPA) < 0) {
                minGPA = gpa;
            }
            if (maxGPA == null || gpa.compareTo(maxGPA) > 0) {
                maxGPA = gpa;
            }
            avgGPA = avgGPA.add(gpa);
            gpaCount++;
        }

        if (gpaCount > 0) {
            avgGPA = avgGPA.divide(BigDecimal.valueOf(gpaCount), RoundingMode.HALF_UP);
        }

        Map<String, BigDecimal> statistics = new HashMap<>();
        statistics.put("min_gpa", minGPA);
        statistics.put("avg_gpa", avgGPA);
        statistics.put("max_gpa", maxGPA);
        return statistics;
    }

    private boolean tableExists(String tableName) throws SQLException {
        String sql = "SELECT EXISTS (SELECT 1 FROM information_schema.tables WHERE table_name = ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tableName);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getBoolean(1);
            }
        }
        return false;
    }

    private List<BigDecimal> queryDatabase(String sql) throws SQLException {
        List<BigDecimal> results = new ArrayList<>();
        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                results.add(rs.getBigDecimal("promedio"));
            }
        }
        return results;
    }

    private void logError(String message) {
        // Implement logging logic here
    }
}