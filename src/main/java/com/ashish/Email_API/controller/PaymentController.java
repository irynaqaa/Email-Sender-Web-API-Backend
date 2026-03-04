package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/logPayment")
    public ResponseEntity<String> logPayment(@RequestBody PaymentTransaction paymentTransaction) {
        try {
            paymentTransaction.setTransactionDate(LocalDateTime.now());
            paymentService.logPaymentDetails(paymentTransaction.getFirstName(), paymentTransaction.getLastName(), paymentTransaction.getPaymentAmount());
            return ResponseEntity.ok("Payment logged successfully");
        } catch (Exception e) {
            logger.error("Error logging payment", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error logging payment: " + e.getMessage());
        }
    }
}