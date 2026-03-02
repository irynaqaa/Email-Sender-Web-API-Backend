package com.ashish.Email_API.service;

import java.util.List;

public class MinimumValueService {
    public Double findMinimum(List<Double> inputList) {
        if (inputList == null || inputList.isEmpty()) {
            throw new IllegalArgumentException("Error: No values provided.");
        }
        Double minValue = inputList.get(0);
        for (Double value : inputList) {
            if (value == null) {
                throw new IllegalArgumentException("Error: Invalid input. All inputs must be numeric.");
            }
            if (value < minValue) {
                minValue = value;
            }
        }
        return minValue;
    }

    public double computeMinimum(List<NumericInput> inputList) {
        if (inputList == null || inputList.isEmpty()) {
            throw new IllegalArgumentException("Error: No values provided.");
        }
        double minValue = inputList.get(0).getValue();
        for (NumericInput input : inputList) {
            if (!isNumeric(input.getValue())) {
                throw new IllegalArgumentException("Error: Invalid input. All inputs must be numeric.");
            }
            if (input.getValue() < minValue) {
                minValue = input.getValue();
            }
        }
        return minValue;
    }

    private boolean isNumeric(double value) {
        return true;
    }
}

class NumericInput {
    private double value;

    public NumericInput(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }
}