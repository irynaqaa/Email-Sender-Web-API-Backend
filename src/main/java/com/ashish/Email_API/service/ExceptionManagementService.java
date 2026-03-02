package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ExceptionManagementService {
    private static final Logger logger = LoggerFactory.getLogger(ExceptionManagementService.class);

    public void manageExceptions(Integer input_id) {
        if (input_id.equals(1)) {
            logger.error("Attempted to process prohibited ID: " + input_id);
            throw new CustomException("NOIDA", "Id one is prohibited");
        }
        // Additional processing can be added here
    }
}