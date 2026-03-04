package com.ashish.Email_API.model;

import java.math.BigDecimal;

public class NumericResponse {
    private BigDecimal minimumValue;

    public NumericResponse(BigDecimal minimumValue) {
        this.minimumValue = minimumValue;
    }

    public BigDecimal getMinimumValue() {
        return minimumValue;
    }
}