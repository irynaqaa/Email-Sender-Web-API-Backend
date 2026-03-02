package com.ashish.Email_API.repository;

import java.util.List;

public class MinimumValueRepository {
    public String computeMinimumValue(List<Number> inputList) {
        if (inputList.isEmpty()) {
            return "Error: No values provided.";
        }
        double minValue = inputList.get(0).doubleValue();
        for (Number value : inputList) {
            if (value == null) {
                return "Error: Invalid input. All inputs must be numeric.";
            }
            if (value.doubleValue() < minValue) {
                minValue = value.doubleValue();
            }
        }
        return String.valueOf(minValue);
    }
}