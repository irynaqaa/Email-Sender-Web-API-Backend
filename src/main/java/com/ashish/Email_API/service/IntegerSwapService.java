package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IntegerSwapService {
    private static final Logger logger = LoggerFactory.getLogger(IntegerSwapService.class);

    @Transactional
    public void swap(Integer firstValue, Integer secondValue) {
        Integer tempValue;
        tempValue = firstValue;
        firstValue = secondValue;
        secondValue = tempValue;
        logger.info("Swapped values: first_value = {}, second_value = {}", firstValue, secondValue);
    }
}