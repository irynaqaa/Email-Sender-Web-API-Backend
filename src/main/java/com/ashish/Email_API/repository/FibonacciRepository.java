package com.ashish.Email_API.repository;

public class FibonacciRepository {
    public int calculateFibonacci(int position) {
        int result;
        int counter;
        int previous1 = 0;
        int previous2 = 1;

        if (position < 1) {
            result = 0;
            logNotice("Fibonacci number at position " + position + " is " + result);
            return result;
        }
        if (position == 1) {
            result = previous1;
            logNotice("Fibonacci number at position " + position + " is " + result);
            return result;
        } else if (position == 2) {
            result = previous2;
            logNotice("Fibonacci number at position " + position + " is " + result);
            return result;
        }

        result = 0;
        for (counter = 3; counter <= position; counter++) {
            result = previous1 + previous2;
            previous1 = previous2;
            previous2 = result;
        }
        logResult(position, result);
        return result;
    }

    private void logResult(int position, int result) {
        // Implement logging logic here
    }

    private void logNotice(String message) {
        // Implement logging logic here
    }
}