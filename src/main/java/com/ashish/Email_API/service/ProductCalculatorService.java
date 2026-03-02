package com.ashish.Email_API.service;

public class ProductCalculatorService {
    public void calculateProduct() {
        double variable = 10;
        final double constant = 2.0;
        double product = constant * variable;
        System.out.println("The product of " + constant + " and " + variable + " is " + product);
    }
}