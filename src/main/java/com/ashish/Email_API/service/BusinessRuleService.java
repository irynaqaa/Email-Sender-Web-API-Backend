package com.ashish.Email_API.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BusinessRuleService {
    private static final Logger logger = LoggerFactory.getLogger(BusinessRuleService.class);

    public void enforceBusinessRule(int inputParameter) throws CustomException {
        final String errorCode = "NOIDA";
        String errorMessage;
        String errorState;
        String errorDetail;
        String errorHint;
        if (inputParameter == 1) {
            errorMessage = "The use of this identifier is prohibited.";
            errorState = "Exception raised due to prohibited identifier.";
            errorDetail = "Input parameter value: " + inputParameter;
            errorHint = "Please use a different identifier.";
            logger.error("Error Code: {}, Message: {}, State: {}, Detail: {}, Hint: {}", errorCode, errorMessage, errorState, errorDetail, errorHint);
            throw new CustomException(errorCode, errorMessage, errorState, errorDetail, errorHint);
        }
    }
}