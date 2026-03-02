package com.ashish.Email_API.repository;

public class VariableScopingRepository {
    public void demonstrateVariableScoping() {
        int days = 0;
        days += 1;
        System.out.println(days);
        
        {
            int days = 0;
            days += 2;
            System.out.println(days);
        }
        
        System.out.println(days);
    }
}