package com.ashish.Email_API.model;

public class StudentResponse {
    private String firstName;
    private String lastName;

    public StudentResponse(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}