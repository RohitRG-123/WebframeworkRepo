package com.myfiles.ms.common.dto;

import java.io.Serializable;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Class used to encapsulate the message string, type, and summary,
 * which will display to the user as a warning, success, or error.
 * 
 * @author ROHAN
 */
@NoArgsConstructor
@AllArgsConstructor
public class ErrorMessage implements Serializable {

    private static final long serialVersionUID = 8032118104883700919L;

    // Error code of the response
    private String errorCode;

    // Error type of the response
    private String errorType;

    // Error message to display
    private String errorMessage;

    // Error link of the validation response
    private String errorLink;

    // Error ID of the validation response
    private String errorId;

    public ErrorMessage(Builder builder) {
    	super();
        this.errorCode = builder.getErrorCode();
        this.errorType = builder.getErrorType();
        this.errorMessage = builder.getErrorMessage();
        this.errorLink = builder.getErrorLink();
        this.errorId = builder.getErrorId();
    }

    // Getters
    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorType() {
        return errorType;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public String getErrorLink() {
        return errorLink;
    }

    public String getErrorId() {
        return errorId;
    }

    /**
     * Builder class for ErrorMessage.
     */
    public static class Builder {

        private String errorCode;
        private String errorType;
        private String errorMessage;
        private String errorLink;
        private String errorId;

        public Builder() {}

        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        public Builder errorType(String errorType) {
            this.errorType = errorType;
            return this;
        }

        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        public Builder errorLink(String errorLink) {
            this.errorLink = errorLink;
            return this;
        }

        public Builder errorId(String errorId) {
            this.errorId = errorId;
            return this;
        }

        public String getErrorCode() {
            return errorCode;
        }

        public String getErrorType() {
            return errorType;
        }

        public String getErrorMessage() {
            return errorMessage;
        }

        public String getErrorLink() {
            return errorLink;
        }

        public String getErrorId() {
            return errorId;
        }

        public ErrorMessage build() {
            return new ErrorMessage(this);
        }
    }
}