package com.ashish.Email_API.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Repository
public class GpaStatisticsRepository {
    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(GpaStatisticsRepository.class);

    public GpaStatisticsRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public GpaStatistics calculateGpaStatistics() {
        Double minGpa = null;
        Double avgGpa = 0.0;
        Double maxGpa = null;
        int gpaCount = 0;

        List<Double> gpas = jdbcTemplate.query("SELECT promedio FROM estudiante", (rs, rowNum) -> rs.getDouble("promedio"));

        if (gpas.isEmpty()) {
            return new GpaStatistics(minGpa, null, maxGpa);
        }

        for (Double currentGpa : gpas) {
            if (minGpa == null || currentGpa < minGpa) {
                minGpa = currentGpa;
            }
            if (maxGpa == null || currentGpa > maxGpa) {
                maxGpa = currentGpa;
            }
            avgGpa += currentGpa;
            gpaCount++;
        }

        if (gpaCount > 0) {
            avgGpa /= gpaCount;
        } else {
            avgGpa = null;
        }

        logExecutionDetails(minGpa, avgGpa, maxGpa);
        return new GpaStatistics(minGpa, avgGpa, maxGpa);
    }

    private void logExecutionDetails(Double minGpa, Double avgGpa, Double maxGpa) {
        logger.info("GPA Statistics - Min: {}, Avg: {}, Max: {}", minGpa, avgGpa, maxGpa);
    }

    public Double getMinimumGPA() {
        try {
            return jdbcTemplate.queryForObject("SELECT MIN(promedio) FROM estudiante", Double.class);
        } catch (Exception e) {
            logError(e);
            return null;
        }
    }

    public Double getAverageGPA() {
        try {
            return jdbcTemplate.queryForObject("SELECT AVG(promedio) FROM estudiante", Double.class);
        } catch (Exception e) {
            logError(e);
            return null;
        }
    }

    public Double getMaximumGPA() {
        try {
            return jdbcTemplate.queryForObject("SELECT MAX(promedio) FROM estudiante", Double.class);
        } catch (Exception e) {
            logError(e);
            return null;
        }
    }

    private void logError(Exception e) {
        logger.error("Error occurred: {}", e.getMessage());
    }
}