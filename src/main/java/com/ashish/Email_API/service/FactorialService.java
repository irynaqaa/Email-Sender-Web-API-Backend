package com.ashish.Email_API.service;

import org.springframework.stereotype.Service;

public interface FactorialService {
    long calculateFactorial(int inputInteger);
}

@Service
class FactorialServiceImpl implements FactorialService {
    public long calculateFactorial(int inputInteger) {
        if (inputInteger < 0) {
            throw new IllegalArgumentException("Factorial is not defined for negative numbers.");
        }
        return factorial(inputInteger);
    }
    
    private long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }
}