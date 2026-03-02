package com.ashish.Email_API.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductCalculationController {
    @GetMapping("/calculateProduct")
    public ResponseEntity<String> calculateProduct() {
        try {
            double variable = 10;
            final double constant = 2.0;
            double product = constant * variable;
            return ResponseEntity.ok("The product of " + constant + " and " + variable + " is " + product);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred: " + e.getMessage());
        }
    }
}