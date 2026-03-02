package com.ashish.Email_API.model;

public class FibonacciCalculation {
    private Integer position;
    private Integer result;
    private Integer counter;
    private Integer fib1;
    private Integer fib2;

    public Integer getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        if (position >= 1) {
            this.position = position;
        } else {
            throw new IllegalArgumentException("Position must be greater than or equal to 1");
        }
    }

    public Integer getResult() {
        return result;
    }

    public void setResult(Integer result) {
        this.result = result;
    }

    public Integer getCounter() {
        return counter;
    }

    public void setCounter(Integer counter) {
        this.counter = counter;
    }

    public Integer getFib1() {
        return fib1;
    }

    public void setFib1(Integer fib1) {
        this.fib1 = fib1;
    }

    public Integer getFib2() {
        return fib2;
    }

    public void setFib2(Integer fib2) {
        this.fib2 = fib2;
    }
}