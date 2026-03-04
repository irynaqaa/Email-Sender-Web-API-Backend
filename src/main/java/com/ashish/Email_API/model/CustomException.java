package com.ashish.Email_API.model;

public class CustomException extends Exception {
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

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getErrorState() {
        return errorState;
    }

    public String getErrorDetail() {
        return errorDetail;
    }

    public String getErrorHint() {
        return errorHint;
    }
}