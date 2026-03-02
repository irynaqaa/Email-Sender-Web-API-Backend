package com.ashish.Email_API.service;

import org.springframework.stereotype.Service;

@Service
public class SwapService {
    public SwapResponse swap(Integer value1, Integer value2) {
        if (value1 == null || value2 == null) {
            throw new IllegalArgumentException("Input values cannot be null.");
        }
        Integer temp = value1;
        value1 = value2;
        value2 = temp;
        return new SwapResponse(value1, value2);
    }
}

class SwapResponse {
    private final Integer value1;
    private final Integer value2;

    public SwapResponse(Integer value1, Integer value2) {
        this.value1 = value1;
        this.value2 = value2;
    }

    public Integer getValue1() {
        return value1;
    }

    public Integer getValue2() {
        return value2;
    }
}