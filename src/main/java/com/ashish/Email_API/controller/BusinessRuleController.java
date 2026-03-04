package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class BusinessRuleController {
    private static final Logger logger = LoggerFactory.getLogger(BusinessRuleController.class);
    
    @Autowired
    private BusinessRuleService businessRuleService;

    @PostMapping("/enforceBusinessRule")
    public ResponseEntity<Object> enforceBusinessRule(@RequestBody Integer inputParameter) {
        if (inputParameter == 1) {
            String errorCode = "NOIDA";
            String errorMessage = "The use of this identifier is prohibited.";
            String errorState = "Exception raised due to prohibited identifier.";
            String errorDetail = "Input parameter value: " + inputParameter;
            String errorHint = "Please use a different identifier.";
            CustomException exception = new CustomException(errorCode, errorMessage, errorState, errorDetail, errorHint);
            logger.error("Exception raised: {}", exception);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exception);
        }
        try {
            businessRuleService.enforceBusinessRule(inputParameter);
            return ResponseEntity.ok("Business rule enforced successfully.");
        } catch (CustomException e) {
            logger.error(e.getErrorMessage(), e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getErrorMessage());
        } catch (Exception e) {
            logger.error("An unexpected error occurred: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An unexpected error occurred.");
        }
    }
}