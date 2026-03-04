package com.ashish.Email_API.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/gpa")
public class GpaController {
    private final GpaService gpaService;
    private static final Logger logger = LoggerFactory.getLogger(GpaController.class);

    public GpaController(GpaService gpaService) {
        this.gpaService = gpaService;
    }

    @GetMapping("/calculate")
    public ResponseEntity<String> calculateGPA() {
        try {
            String result = gpaService.calculateTotalGPA();
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            logger.error("Error calculating GPA: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error calculating GPA.");
        }
    }
}