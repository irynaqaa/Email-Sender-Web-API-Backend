package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/students")
public class StudentPerformanceController {

    private static final Logger logger = LoggerFactory.getLogger(StudentPerformanceController.class);

    @Autowired
    private StudentPerformanceService studentPerformanceService;

    @GetMapping("/performance")
    public ResponseEntity<String> calculatePerformance() {
        try {
            String result = studentPerformanceService.calculatePerformance();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("Error calculating performance", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error calculating performance");
        }
    }
}