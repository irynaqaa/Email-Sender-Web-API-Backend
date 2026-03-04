package com.ashish.Email_API.exception;

public class TableNotFoundException extends RuntimeException {
    public TableNotFoundException() {
        super("The table 'estudiante' does not exist.");
    }
}