package com.ashish.Email_API.model;

import javax.validation.constraints.NotNull;

public class FibonacciRequest {
    @NotNull
    private Integer position;

    public FibonacciRequest() {
    }

    public FibonacciRequest(Integer position) {
        this.position = position;
    }

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }
}