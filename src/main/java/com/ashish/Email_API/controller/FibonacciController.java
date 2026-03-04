package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/fibonacci")
public class FibonacciController {
    private static final Logger logger = LoggerFactory.getLogger(FibonacciController.class);

    @Autowired
    private FibonacciService fibonacciService;

    @PostMapping
    public ResponseEntity<FibonacciResponse> calculateFibonacci(@RequestBody FibonacciRequest request) {
        int position = request.getPosition();
        if (position < 1) {
            FibonacciResponse response = new FibonacciResponse();
            response.setResult(0);
            return ResponseEntity.ok(response);
        }
        int result = fibonacciService.calculateFibonacci(position);
        FibonacciResponse response = new FibonacciResponse();
        response.setResult(result);
        logger.info("Fibonacci number at position {} is {}", position, result);
        return ResponseEntity.ok(response);
    }
}