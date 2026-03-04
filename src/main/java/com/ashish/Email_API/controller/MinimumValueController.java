package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.ashish.Email_API.service.MinimumValueService;
import com.ashish.Email_API.model.NumericArray;
import com.ashish.Email_API.model.NumericResponse;

@RestController
public class MinimumValueController {
    @Autowired
    private MinimumValueService minimumValueService;

    @PostMapping("/compute-minimum")
    public ResponseEntity<?> computeMinimum(@RequestBody NumericArray numericArray) {
        if (numericArray == null || numericArray.getValues() == null || numericArray.getValues().length == 0) {
            return ResponseEntity.badRequest().body("Input array is empty or null");
        }
        NumericResponse response = minimumValueService.computeMinimumValue(numericArray.getValues());
        return ResponseEntity.ok(response);
    }
}