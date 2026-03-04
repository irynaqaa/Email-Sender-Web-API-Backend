package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TransactionController {
    @Autowired
    private TransactionService transactionService;

    @GetMapping("/transaction_test")
    public ResponseEntity<List<Numbert>> transactionTest() {
        List<Numbert> result;
        for (int currentInteger = 0; currentInteger <= 5; currentInteger++) {
            try {
                transactionService.processTransaction(currentInteger);
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
            }
        }
        result = transactionService.getAllRecords();
        return ResponseEntity.ok(result);
    }
}