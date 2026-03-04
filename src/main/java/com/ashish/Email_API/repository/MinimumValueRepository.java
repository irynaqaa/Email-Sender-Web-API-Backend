package com.ashish.Email_API.repository;

import java.util.Arrays;

public class MinimumValueRepository {

    public double computeMinimumValue(Double... inputValues) {
        if (inputValues == null || inputValues.length == 0) {
            throw new IllegalArgumentException("Input array is empty or null");
        }
        double minValue = inputValues[0];
        for (int i = 1; i < inputValues.length; i++) {
            double currentValue = inputValues[i];
            if (currentValue < minValue) {
                minValue = currentValue;
            }
        }
        System.out.println("Minimum value computed: " + minValue);
        return minValue;
    }
}