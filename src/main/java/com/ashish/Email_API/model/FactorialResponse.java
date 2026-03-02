package com.ashish.Email_API.model;

import lombok.Data;

@Data
public class FactorialResponse {
    private Long result;

    public FactorialResponse(Long result) {
        this.result = result;
    }

    public Long getResult() {
        return result;
    }

    public void setResult(Long result) {
        this.result = result;
    }
}