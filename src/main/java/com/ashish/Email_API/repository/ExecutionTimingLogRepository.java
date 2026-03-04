package com.ashish.Email_API.repository;

import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ExecutionTimingLogRepository {
    private static final Logger logger = LoggerFactory.getLogger(ExecutionTimingLogRepository.class);

    public void logExecutionTiming() {
        LocalDateTime created_at = LocalDateTime.now();
        logger.info("Execution started at: " + created_at);
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            logger.error("Execution interrupted", e);
        }
        LocalDateTime end_at = LocalDateTime.now();
        logger.info("Execution resumed at: " + end_at);
        int execution_duration = 10;
        logger.info("Execution duration: " + execution_duration + " seconds");
    }
}