package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public interface FibonacciService {
    int calculateFibonacci(int position);
}

@Service
public class FibonacciServiceImpl implements FibonacciService {
    private static final Logger logger = LoggerFactory.getLogger(FibonacciServiceImpl.class);

    @Override
    public int calculateFibonacci(int position) {
        if (position < 1) {
            return 0;
        }
        int previous1 = 0;
        int previous2 = 1;
        int result = 0;
        if (position == 1) {
            return previous1;
        } else if (position == 2) {
            return previous2;
        }
        for (int counter = 3; counter <= position; counter++) {
            result = previous1 + previous2;
            previous1 = previous2;
            previous2 = result;
        }
        logger.info("Fibonacci number at position {} is {}", position, result);
        return result;
    }
}