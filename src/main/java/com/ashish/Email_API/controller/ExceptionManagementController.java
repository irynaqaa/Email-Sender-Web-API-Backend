package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class ExceptionManagementController {
    private static final Logger log = LoggerFactory.getLogger(ExceptionManagementController.class);

    @Autowired
    private ExceptionManagementService exceptionManagementService;

    @PostMapping("/manage-exceptions")
    public ResponseEntity<Void> manageExceptionsPost(@RequestParam Integer input_id) {
        try {
            if (input_id.equals(1)) {
                throw new CustomException("NOIDA", "Id one is prohibited");
            }
            return ResponseEntity.ok().build();
        } catch (CustomException e) {
            log.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            String sqlState = e.getSQLState();
            String messageText = e.getMessage();
            String context = e.getStackTrace().toString();
            log.error("Error occurred: SQLSTATE: {}, Message: {}, Context: {}", sqlState, messageText, context);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/manage-exceptions/{input_id}")
    public ResponseEntity<Void> manageExceptionsGet(@PathVariable Integer input_id) {
        try {
            if (input_id.equals(1)) {
                throw new CustomException("NOIDA", "Id one is prohibited");
            }
            exceptionManagementService.validateInputId(input_id);
            return ResponseEntity.ok().build();
        } catch (CustomException e) {
            log.error(e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            String diagnosticInfo = String.format("Error occurred: SQLSTATE: %s, Message: %s", e.getSQLState(), e.getMessage());
            log.error(diagnosticInfo);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}