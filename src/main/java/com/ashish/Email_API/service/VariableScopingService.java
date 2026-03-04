package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VariableScopingService {
    private static final Logger logger = LoggerFactory.getLogger(VariableScopingService.class);

    public void demonstrateVariableScoping() {
        try {
            int outerVar = 0;
            outerVar += 1;
            logger.info("Outer variable value: " + outerVar);
            innerBlock();
            logger.info("Outer variable value after inner block: " + outerVar);
            logger.info("Outer variable value (repeat): " + outerVar);
        } catch (Exception e) {
            logger.error("Error during variable scoping demonstration: ", e);
        }
    }

    private void innerBlock() {
        int innerVar = 0;
        innerVar += 2;
        logger.info("Inner variable value: " + innerVar);
    }
}