package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SwapService {
    private final Logger logger = LoggerFactory.getLogger(SwapService.class);

    @Transactional
    public void swapValues(IntegerSwap swapRequest) {
        try {
            logger.info("Before Swap: first_value = {}, second_value = {}", swapRequest.getFirstValue(), swapRequest.getSecondValue());
            Integer tempValue = swapRequest.getFirstValue();
            swapRequest.setFirstValue(swapRequest.getSecondValue());
            swapRequest.setSecondValue(tempValue);
            logger.info("After Swap: first_value = {}, second_value = {}", swapRequest.getFirstValue(), swapRequest.getSecondValue());
        } catch (Exception e) {
            logger.error("An error occurred during the swap operation: {}", e.getMessage());
        }
    }
}