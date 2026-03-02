package com.ashish.Email_API.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/minimum-value")
public class MinimumValueController {
    private final MinimumValueService minimumValueService;

    public MinimumValueController(MinimumValueService minimumValueService) {
        this.minimumValueService = minimumValueService;
    }

    @GetMapping
    public ResponseEntity<?> computeMinimumValue(@RequestParam List<Double> inputList) {
        if (inputList == null || inputList.isEmpty()) {
            return ResponseEntity.badRequest().body("Error: No values provided.");
        }
        Double minValue = inputList.get(0);
        for (Double value : inputList) {
            if (value == null) {
                return ResponseEntity.badRequest().body("Error: Invalid input. All inputs must be numeric.");
            }
            if (value < minValue) {
                minValue = value;
            }
        }
        return ResponseEntity.ok(minValue);
    }

    @PostMapping("/compute-minimum")
    public ResponseEntity<?> computeMinimumValue(@RequestBody List<NumericInput> inputList) {
        if (inputList == null || inputList.isEmpty()) {
            return ResponseEntity.badRequest().body("Error: No values provided.");
        }
        try {
            double minValue = minimumValueService.computeMinimum(inputList);
            return ResponseEntity.ok(minValue);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}