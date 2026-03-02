package com.ashish.Email_API.service;

public class FibonacciService {
    public Integer calculateFibonacci(int position) {
        if (position < 1) {
            return 0;
        }
        int fib1 = 0;
        int fib2 = 1;
        int result = 0;
        int counter = 1;
        while (counter <= position) {
            if (counter == 1) {
                result = fib1;
            } else if (counter == 2) {
                result = fib2;
            } else {
                result = fib1 + fib2;
                fib1 = fib2;
                fib2 = result;
            }
            counter++;
        }
        return result;
    }
}