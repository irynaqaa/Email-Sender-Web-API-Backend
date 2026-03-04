package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ExecutionTimingService {
    private static final Logger LOG = LoggerFactory.getLogger(ExecutionTimingService.class);

    @Autowired
    private ExecutionTimingLogRepository executionTimingLogRepository;

    public void logExecutionTiming() {
        LocalDateTime createdAt = LocalDateTime.now();
        LOG.info("Execution started at: " + createdAt);
        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            LOG.error("Execution interrupted", e);
        }
        LocalDateTime endTime = LocalDateTime.now();
        LOG.info("Execution resumed at: " + endTime);
        Integer executionDuration = 10;
        LOG.info("Execution duration: " + executionDuration + " seconds");
        ExecutionTimingLog log = new ExecutionTimingLog(createdAt, executionDuration);
        executionTimingLogRepository.save(log);
    }
}