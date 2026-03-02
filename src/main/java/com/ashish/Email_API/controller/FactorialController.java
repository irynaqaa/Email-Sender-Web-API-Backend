package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

@Api(value = "Factorial Calculation")
@RestController
@RequestMapping("/calculateFactorial")
public class FactorialController {

    @Autowired
    private FactorialService factorialService;

    @ApiOperation(value = "Calculate Factorial of a non-negative integer")
    @PostMapping
    public ResponseEntity<FactorialResponse> calculateFactorial(@RequestBody FactorialRequest request) {
        if (request.getInputInteger() < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        long result = factorialService.calculateFactorial(request.getInputInteger());
        return ResponseEntity.ok(new FactorialResponse(result));
    }
}