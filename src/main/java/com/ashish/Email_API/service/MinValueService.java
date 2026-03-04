package com.ashish.Email_API.service;

import org.springframework.stereotype.Service;

@Service
public class MinValueService {
    public NumericResponse computeMinimum(Number[] inputValues) {
        if (inputValues == null || inputValues.length == 0) {
            throw new IllegalArgumentException("Input array is empty or null");
        }
        Number minValue = inputValues[0];
        for (int i = 1; i < inputValues.length; i++) {
            Number currentValue = inputValues[i];
            if (currentValue.doubleValue() < minValue.doubleValue()) {
                minValue = currentValue;
            }
        }
        System.out.println("Minimum value computed: " + minValue);
        return new NumericResponse(minValue);
    }
}

class NumericResponse {
    private Number minValue;

    public NumericResponse(Number minValue) {
        this.minValue = minValue;
    }

    public Number getMinValue() {
        return minValue;
    }
}