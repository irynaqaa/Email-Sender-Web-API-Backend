package com.ashish.Email_API.service;

import org.springframework.stereotype.Service;

@Service
public class SwapNumbersService {
    public Integer[] swap(Integer value1, Integer value2) {
        if (value1 == null || value2 == null) {
            throw new IllegalArgumentException("Input values must not be null.");
        }
        Integer temp = value1;
        value1 = value2;
        value2 = temp;
        return new Integer[]{value1, value2};
    }
}