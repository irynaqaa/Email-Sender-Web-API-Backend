package com.ashish.Email_API.repository;

public class ExceptionManagementRepository {
    public void manageExceptions(int inputId) throws CustomException {
        final String errorCode = "NOIDA";
        final String errorMessage = "Id one is prohibited";
        try {
            if (inputId == 1) {
                throw new CustomException(errorCode, errorMessage);
            }
            // Additional processing can be added here
        } catch (Exception e) {
            String sqlState = e instanceof SQLException ? ((SQLException) e).getSQLState() : "N/A";
            String messageText = e.getMessage() != null ? e.getMessage() : "N/A";
            String context = e.getStackTrace() != null ? e.getStackTrace().toString() : "N/A";
            logError("Error occurred: SQLSTATE: " + sqlState + ", Message: " + messageText + ", Context: " + context);
        }
    }

    private void logError(String diagnosticInfo) {
        System.err.println(diagnosticInfo);
    }
}

class CustomException extends Exception {
    private String errorCode;

    public CustomException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }

    public String getErrorCode() {
        return errorCode;
    }
}