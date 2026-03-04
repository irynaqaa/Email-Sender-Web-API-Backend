package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ashish.Email_API.service.ExecutionTimingService;

@RestController
@RequestMapping("/api/timing")
public class ExecutionTimingController {
    @Autowired
    private ExecutionTimingService executionTimingService;

    @PostMapping("/log")
    public ResponseEntity<String> logExecutionTiming() {
        executionTimingService.logExecutionTiming();
        return ResponseEntity.ok("Execution timing logged successfully.");
    }

    @GetMapping("/manage-timing")
    public ResponseEntity<String> manageExecutionTiming() {
        try {
            executionTimingService.logExecutionTiming();
            return ResponseEntity.ok("Execution timing logged successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error logging execution timing");
        }
    }
}