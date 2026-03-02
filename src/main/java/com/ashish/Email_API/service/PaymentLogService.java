package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PaymentLogService {
    private static final Logger logger = LoggerFactory.getLogger(PaymentLogService.class);
    private final PaymentLogRepository paymentLogRepository;

    public PaymentLogService(PaymentLogRepository paymentLogRepository) {
        this.paymentLogRepository = paymentLogRepository;
    }

    public void logPaymentDetails() {
        try {
            Integer counter = 1;
            String firstName = "Hydrax";
            String lastName = "Do Santos";
            BigDecimal paymentAmount = new BigDecimal("2000000.5");
            LocalDateTime transactionDate = LocalDateTime.now();

            String logMessage = "Payment Log: Counter=" + counter + ", First Name=" + firstName + ", Last Name=" + lastName + ", Payment Amount=" + paymentAmount + ", Transaction Date=" + transactionDate;

            logger.info(logMessage);

            PaymentLog paymentLog = new PaymentLog();
            paymentLog.setCounter(counter);
            paymentLog.setFirstName(firstName);
            paymentLog.setLastName(lastName);
            paymentLog.setPaymentAmount(paymentAmount);
            paymentLog.setTransactionDate(transactionDate);
            paymentLogRepository.save(paymentLog);
        } catch (Exception e) {
            logger.error("Error logging payment details", e);
        }
    }
}