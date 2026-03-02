package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class TimeTrackingService {
    private static final Logger logger = LoggerFactory.getLogger(TimeTrackingService.class);

    public TimeLog demonstrateTimeTracking() {
        LocalDateTime initialTime;
        LocalDateTime finalTime;
        Duration elapsedTime;

        initialTime = LocalDateTime.now();
        logger.info("Initial Time: {}", initialTime);

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {
            logger.error("Sleep interrupted", e);
            throw new RuntimeException("Error during sleep", e);
        }

        finalTime = LocalDateTime.now();
        logger.info("Final Time: {}", finalTime);

        elapsedTime = Duration.between(initialTime, finalTime);
        logger.info("Elapsed Time: {} milliseconds", elapsedTime.toMillis());

        TimeLog timeLog = new TimeLog();
        timeLog.setInitialTime(initialTime);
        timeLog.setFinalTime(finalTime);
        timeLog.setElapsedTime(elapsedTime);
        return timeLog;
    }
}