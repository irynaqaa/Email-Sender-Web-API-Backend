package com.ashish.Email_API.controller;

import com.ashish.Email_API.service.GpaStatisticsService;
import com.ashish.Email_API.model.GpaStatistics;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class GpaStatisticsController {
    private final GpaStatisticsService gpaStatisticsService;
    private static final Logger logger = LoggerFactory.getLogger(GpaStatisticsController.class);

    public GpaStatisticsController(GpaStatisticsService gpaStatisticsService) {
        this.gpaStatisticsService = gpaStatisticsService;
    }

    @GetMapping("/gpa/statistics")
    public ResponseEntity<GpaStatistics> getGpaStatistics() {
        try {
            GpaStatistics stats = gpaStatisticsService.calculateGpaStatistics();
            return ResponseEntity.ok(stats);
        } catch (Exception e) {
            logError(e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    private void logError(Exception e) {
        logger.error("Error calculating GPA statistics", e);
    }
}