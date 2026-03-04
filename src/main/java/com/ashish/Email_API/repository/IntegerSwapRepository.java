package com.ashish.Email_API.repository;

import java.util.logging.Level;
import java.util.logging.Logger;

public class IntegerSwapRepository {
    private static final Logger logger = Logger.getLogger(IntegerSwapRepository.class.getName());

    public void swapTwoIntegerValues(Integer firstValue, Integer secondValue) {
        try {
            logger.log(Level.INFO, "Before Swap: first_value = {0}, second_value = {1}", new Object[]{firstValue, secondValue});
            Integer tempValue = firstValue;
            firstValue = secondValue;
            secondValue = tempValue;
            logger.log(Level.INFO, "After Swap: first_value = {0}, second_value = {1}", new Object[]{firstValue, secondValue});
        } catch (Exception e) {
            logger.log(Level.SEVERE, "An error occurred during swapping", e);
        }
    }
}