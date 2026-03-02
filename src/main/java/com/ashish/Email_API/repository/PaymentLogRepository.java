package com.ashish.Email_API.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentLogRepository {
    private static final Logger logger = LoggerFactory.getLogger(PaymentLogRepository.class);

    public void logPaymentDetails() {
        int counter = 1;
        String firstName = "Hydrax";
        String lastName = "Do Santos";
        BigDecimal paymentAmount = new BigDecimal("2000000.5");
        LocalDateTime transactionDate = LocalDateTime.now();
        String logMessage = "Payment Log: Counter=" + counter + ", First Name=" + firstName + ", Last Name=" + lastName + ", Payment Amount=" + paymentAmount + ", Transaction Date=" + transactionDate;

        try {
            logger.info(logMessage);
        } catch (Exception e) {
            logger.error("Error logging payment details", e);
        }
    }
}