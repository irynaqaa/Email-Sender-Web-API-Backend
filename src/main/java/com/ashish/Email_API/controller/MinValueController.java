package com.ashish.Email_API.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.ashish.Email_API.service.MinValueService;
import com.ashish.Email_API.model.NumericArray;
import com.ashish.Email_API.model.NumericResponse;

@RestController
public class MinValueController {

    private static final Logger logger = LoggerFactory.getLogger(MinValueController.class);
    private final MinValueService minValueService;

    public MinValueController(MinValueService minValueService) {
        this.minValueService = minValueService;
    }

    @PostMapping("/compute-minimum")
    public ResponseEntity<NumericResponse> computeMinimum(@RequestBody NumericArray numericArray) {
        logger.info("Received input: {}", numericArray);
        if (numericArray == null || numericArray.getValues() == null || numericArray.getValues().length == 0) {
            logger.error("Input array is empty or null");
            throw new IllegalArgumentException("Input array is empty or null");
        }
        NumericResponse response = minValueService.computeMinimum(numericArray.getValues());
        logger.info("Computed minimum value: {}", response);
        return ResponseEntity.ok(response);
    }
}