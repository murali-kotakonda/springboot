package com.interview.loandesk.risk;

/** Thrown when risk-service cannot give a usable answer. The message is safe to show to users. */
public class RiskServiceException extends RuntimeException {

    public RiskServiceException(String message) {
        super(message);
    }

    public RiskServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
