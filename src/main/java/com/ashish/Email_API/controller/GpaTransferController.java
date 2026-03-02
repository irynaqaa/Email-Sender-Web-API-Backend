package com.ashish.Email_API.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api/gpa")
public class GpaTransferController {
    private final GpaTransferService gpaTransferService;
    private static final Logger logger = LoggerFactory.getLogger(GpaTransferController.class);

    @Autowired
    public GpaTransferController(GpaTransferService gpaTransferService) {
        this.gpaTransferService = gpaTransferService;
    }

    @PostMapping("/transferGPA")
    public ResponseEntity<String> transferGPA(@RequestBody GpaTransferRequest request) {
        logger.info("Received GPA transfer request: {}", request);
        
        if (request.getSender_id() == null || request.getReceiver_id() == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Sender ID and Receiver ID must not be null.");
        }
        
        if (request.getGpa_amount() <= 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("GPA amount must be positive.");
        }
        
        String response = gpaTransferService.transferGPA(request.getSender_id(), request.getReceiver_id(), request.getGpa_amount());
        
        if (response.startsWith("Error")) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        return ResponseEntity.ok(response);
    }
}