package com.ashish.Email_API.exception;

public class CustomException extends RuntimeException {
    private String errorCode;
    private String errorMessage;
    private String errorState;
    private String errorDetail;
    private String errorHint;

    public CustomException(String errorCode, String errorMessage, String errorState, String errorDetail, String errorHint) {
        super(errorMessage);
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
        this.errorState = errorState;
        this.errorDetail = errorDetail;
        this.errorHint = errorHint;
    }

    @Override
    public String toString() {
        return "CustomException{errorCode='" + errorCode + '\', errorMessage='" + errorMessage + '\', errorState='" + errorState + '\', errorDetail='" + errorDetail + '\', errorHint='" + errorHint + '\'}';
    }
}