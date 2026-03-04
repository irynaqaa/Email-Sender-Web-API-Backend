package com.ashish.Email_API.repository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BusinessRuleRepository {
    private static final Logger log = LoggerFactory.getLogger(BusinessRuleRepository.class);

    public void enforceBusinessRule(int inputParameter) {
        String errorCode = "NOIDA";
        String errorMessage;
        String errorState;
        String errorDetail;
        String errorHint;

        try {
            if (inputParameter == 1) {
                errorMessage = "The use of this identifier is prohibited.";
                errorState = "Exception raised due to prohibited identifier.";
                errorDetail = "Input parameter value: " + inputParameter;
                errorHint = "Please use a different identifier.";
                logException(errorCode, errorMessage, errorState, errorDetail, errorHint);
                throw new CustomException(errorCode, errorMessage, errorDetail, errorHint, errorState);
            }
        } catch (Exception e) {
            log.error("An unexpected error occurred: " + e.getMessage());
        }
    }

    private void logException(String errorCode, String errorMessage, String errorState, String errorDetail, String errorHint) {
        log.error("Error Code: {}, Message: {}, State: {}, Detail: {}, Hint: {}", errorCode, errorMessage, errorState, errorDetail, errorHint);
    }
}