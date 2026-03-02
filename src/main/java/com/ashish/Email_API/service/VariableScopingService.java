package com.ashish.Email_API.service;

public class VariableScopingService {
    public void demonstrateVariableScoping() {
        try {
            int outerDays = 0;
            outerDays++;
            System.out.println(outerDays);
            
            demonstrateInnerScope();
            
            System.out.println(outerDays);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void demonstrateInnerScope() {
        int innerDays = 0;
        innerDays += 2;
        System.out.println(innerDays);
    }
}