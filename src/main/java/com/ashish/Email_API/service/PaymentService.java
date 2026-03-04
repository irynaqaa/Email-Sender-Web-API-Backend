package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class PaymentService {
    private static Integer counter = 1;
    private static final Logger logger = LoggerFactory.getLogger(PaymentService.class);
    private final PaymentTransactionRepository paymentTransactionRepository;

    public PaymentService(PaymentTransactionRepository paymentTransactionRepository) {
        this.paymentTransactionRepository = paymentTransactionRepository;
    }

    public void logPaymentDetails(String firstName, String lastName, BigDecimal paymentAmount) {
        try {
            LocalDateTime transactionDate = LocalDateTime.now();
            PaymentTransaction transaction = new PaymentTransaction();
            transaction.setCounter(counter);
            transaction.setFirstName(firstName);
            transaction.setLastName(lastName);
            transaction.setPaymentAmount(paymentAmount);
            transaction.setTransactionDate(transactionDate);
            
            String logMessage = "Transaction " + counter + ": " + firstName + " " + lastName + " paid " + paymentAmount + " on " + transactionDate;
            logger.info(logMessage);
            
            paymentTransactionRepository.save(transaction);
            counter++;
        } catch (Exception e) {
            logger.error("Error logging payment details", e);
        }
    }
}