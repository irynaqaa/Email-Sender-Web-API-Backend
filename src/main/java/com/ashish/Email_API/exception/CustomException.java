package com.ashish.Email_API.exception;

public class CustomException extends RuntimeException {
    private String errorCode;
    private String errorMessage;

    public CustomException(String errorCode, String errorMessage) {
        super(errorMessage);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    @Override
    public String toString() {
        return String.format("Error Code: %s, Message: %s", errorCode, errorMessage);
    }
}