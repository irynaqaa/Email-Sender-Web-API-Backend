package com.ashish.Email_API.service;

import org.springframework.jdbc.core.JdbcTemplate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class GpaService {
    private final JdbcTemplate jdbcTemplate;
    private static final Logger logger = LoggerFactory.getLogger(GpaService.class);

    public GpaService(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String calculateTotalGPA() {
        double total;
        String res;
        total = jdbcTemplate.queryForObject("SELECT COALESCE(SUM(promedio), 0) FROM estudiante", Double.class);
        if (total > 0) {
            if (total > 100) {
                res = "ok";
            } else if (total > 50 && total <= 100) {
                res = "kind";
            } else {
                res = "yes";
            }
            logger.info(String.format("Total GPA: %.2f, Category: %s", total, res));
            return String.format("Total GPA: %.2f, Category: %s", total, res);
        } else {
            logger.info("No students found.");
            return "No students found.";
        }
    }
}