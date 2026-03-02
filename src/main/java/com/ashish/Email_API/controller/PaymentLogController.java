package com.ashish.Email_API.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ashish.Email_API.service.PaymentLogService;

@RestController
@RequestMapping("/api")
public class PaymentLogController {
    private final PaymentLogService paymentLogService;

    @Autowired
    public PaymentLogController(PaymentLogService paymentLogService) {
        this.paymentLogService = paymentLogService;
    }

    @PostMapping("/logPayment")
    public ResponseEntity<String> logPayment() {
        try {
            paymentLogService.logPaymentDetails();
            return ResponseEntity.ok("Payment logged successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error logging payment");
        }
    }
}