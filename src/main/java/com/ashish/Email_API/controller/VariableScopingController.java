package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ashish.Email_API.service.VariableScopingService;

@RestController
public class VariableScopingController {
    @Autowired
    private VariableScopingService variableScopingService;

    @GetMapping("/variable-scoping")
    public ResponseEntity<String> demonstrateVariableScoping() {
        try {
            variableScopingService.demonstrateVariableScoping();
            return ResponseEntity.ok("Variable scoping demonstration executed successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error executing variable scoping demonstration.");
        }
    }
}