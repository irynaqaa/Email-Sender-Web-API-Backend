package com.ashish.Email_API.service;

public class ProductCalculationService {
    private final double variable = 10;
    private final double constant = 2.0;

    /**
     * Method to calculate product of constant and variable.
     * @return String message containing the product result.
     */
    public String calculateProduct() {
        try {
            double product = constant * variable;
            System.out.println("The product of " + constant + " and " + variable + " is " + product);
            return "The product of " + constant + " and " + variable + " is " + product;
        } catch (Exception e) {
            throw new RuntimeException("Error calculating product: " + e.getMessage());
        }
    }
}