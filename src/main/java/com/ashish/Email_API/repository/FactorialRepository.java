package com.ashish.Email_API.repository;

import java.math.BigInteger;

public class FactorialRepository {
    public BigInteger calculateFactorial(int input_number) {
        validateInput(input_number);
        if (input_number == 0 || input_number == 1) {
            return BigInteger.ONE;
        }
        return iterative_factorial(input_number);
    }

    private void validateInput(int input_number) {
        if (input_number < 0) {
            throw new IllegalArgumentException("Input must be a non-negative integer.");
        }
    }

    private BigInteger recursive_factorial(int n) {
        if (n <= 1) {
            return BigInteger.ONE;
        } else {
            return BigInteger.valueOf(n).multiply(recursive_factorial(n - 1));
        }
    }

    private BigInteger iterative_factorial(int input_number) {
        BigInteger result = BigInteger.ONE;
        for (int current_value = input_number; current_value >= 1; current_value--) {
            result = result.multiply(BigInteger.valueOf(current_value));
            log("Current value: " + current_value);
        }
        log("Final result: " + result);
        return result;
    }

    private void log(String message) {
        System.out.println(message);
    }
}