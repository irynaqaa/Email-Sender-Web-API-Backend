package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SwapNumbersController {
    @Autowired
    private SwapService swapService;

    @PostMapping("/swap_numbers")
    public ResponseEntity<SwapResponse> swapNumbers(@RequestBody SwapRequest request) {
        if (request.getValue1() == null || request.getValue2() == null) {
            return ResponseEntity.badRequest().body(new SwapResponse("Error: Input values cannot be null."));
        }
        if (!(request.getValue1() instanceof Integer) || !(request.getValue2() instanceof Integer)) {
            return ResponseEntity.badRequest().body(new SwapResponse("Error: Input values must be integers."));
        }
        SwapResponse response = swapService.swap(request.getValue1(), request.getValue2());
        return ResponseEntity.ok(response);
    }
}