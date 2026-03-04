package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigInteger;

@RestController
@RequestMapping("/calculate-factorial")
public class FactorialController {
    @Autowired
    private FactorialService factorialService;

    @PostMapping
    public ResponseEntity<FactorialResponse> calculateFactorial(@RequestBody FactorialRequest request) {
        if (request.getInputNumber() < 0) {
            throw new InvalidInputException("Input must be a non-negative integer.");
        }
        BigInteger result = factorialService.calculateFactorial(request.getInputNumber());
        return ResponseEntity.ok(new FactorialResponse(result));
    }
}