package com.ashish.Email_API.model;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

public class FactorialRequest {
    @NotNull
    @Min(0)
    private Integer inputNumber;

    public FactorialRequest() {
    }

    public FactorialRequest(Integer inputNumber) {
        this.inputNumber = inputNumber;
    }

    public Integer getInputNumber() {
        return inputNumber;
    }

    public void setInputNumber(Integer inputNumber) {
        this.inputNumber = inputNumber;
    }
}