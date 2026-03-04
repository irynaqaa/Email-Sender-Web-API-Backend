package com.ashish.Email_API.service;

import java.math.BigInteger;

public class InvalidInputException extends RuntimeException {
    public InvalidInputException(String message) {
        super(message);
    }
}

@Service
public class FactorialService {
    public BigInteger calculateFactorial(int inputNumber) {
        if (inputNumber < 0) {
            throw new InvalidInputException("Input must be a non-negative integer.");
        }
        if (inputNumber == 0 || inputNumber == 1) {
            return BigInteger.ONE;
        }
        BigInteger recursiveResult = recursiveFactorial(inputNumber);
        BigInteger iterativeResult = iterativeFactorial(inputNumber);
        return iterativeResult;
    }
    
    private BigInteger recursiveFactorial(int n) {
        if (n <= 1) {
            return BigInteger.ONE;
        } else {
            return BigInteger.valueOf(n).multiply(recursiveFactorial(n - 1));
        }
    }
    
    private BigInteger iterativeFactorial(int inputNumber) {
        BigInteger result = BigInteger.ONE;
        for (int currentValue = inputNumber; currentValue > 0; currentValue--) {
            result = result.multiply(BigInteger.valueOf(currentValue));
            System.out.println("Current value: " + currentValue);
        }
        System.out.println("Final result: " + result);
        return result;
    }
}