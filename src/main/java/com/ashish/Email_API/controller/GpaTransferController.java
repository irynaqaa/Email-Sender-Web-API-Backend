package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.util.logging.Logger;

@RestController
@RequestMapping("/api/gpa/transfer")
public class GpaTransferController {
    @Autowired
    private GpaTransferService gpaTransferService;
    private static final Logger logger = Logger.getLogger(GpaTransferController.class.getName());

    @PostMapping
    public ResponseEntity<String> transferGpa(@RequestBody GpaTransferRequest request) {
        if (request.getAmount() <= 0) {
            return ResponseEntity.badRequest().body("Error: Transfer amount must be positive.");
        }
        String result = gpaTransferService.transferGPA(request.getSenderID(), request.getReceiverID(), request.getAmount());
        logger.info("GPA transfer transaction at " + LocalDateTime.now() + ": " + result);
        return ResponseEntity.ok(result);
    }
}