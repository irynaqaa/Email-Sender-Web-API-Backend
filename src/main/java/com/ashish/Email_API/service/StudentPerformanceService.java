package com.ashish.Email_API.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.dao.DataAccessException;

import java.math.BigDecimal;

public interface StudentPerformanceService {
    String calculatePerformance();
}

@Service
class StudentPerformanceServiceImpl implements StudentPerformanceService {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    private static final BigDecimal THRESHOLD_OK = new BigDecimal(100);
    private static final BigDecimal THRESHOLD_KIND = new BigDecimal(50);

    public String calculatePerformance() {
        BigDecimal total;
        String res;
        String sql = "SELECT SUM(promedio) FROM estudiante";
        try {
            total = jdbcTemplate.queryForObject(sql, BigDecimal.class);
            if (total != null) {
                if (total.compareTo(THRESHOLD_OK) > 0) {
                    res = "ok";
                } else if (total.compareTo(THRESHOLD_KIND) > 0) {
                    res = "kind";
                } else {
                    res = "yes";
                }
                System.out.println(String.format("Total: %s, Performance: %s", total, res));
                return String.format("Total: %s, Performance: %s", total, res);
            } else {
                System.out.println("No students found.");
                return "No students found.";
            }
        } catch (DataAccessException e) {
            throw new RuntimeException("Error accessing student data.", e);
        }
    }
}