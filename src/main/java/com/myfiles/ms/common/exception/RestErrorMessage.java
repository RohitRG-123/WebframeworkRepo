package com.myfiles.ms.common.exception;

import java.io.Serializable;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

/**
 * This class is used when there is an HTTP 400 (or similar) exception from calling a REST API.
 * 
 * @author ROHAN
 */
public class RestErrorMessage extends ResponseStatusException implements Serializable {

    private static final long serialVersionUID = -6432248706702724487L;

    /**
     * Application error code to return.
     */
    private final String errorCode;

    /**
     * Error link of the validation response.
     */
    private final String errorLink;

    /**
     * Error ID of the validation response.
     */
    private final String errorId;

    /**
     * Constructor with a response status.
     *
     * @param status the HTTP status (required)
     */
    public RestErrorMessage(HttpStatus status) {
        super(status);
        this.errorCode = null;
        this.errorLink = null;
        this.errorId = null;
    }

    /**
     * Constructor with a response status and a reason.
     *
     * @param status the HTTP status (required)
     * @param reason the associated reason (optional)
     */
    public RestErrorMessage(HttpStatus status, String reason) {
        super(status, reason);
        this.errorCode = null;
        this.errorLink = null;
        this.errorId = null;
    }

    /**
     * Constructor with a response status, reason, and nested cause.
     *
     * @param status the HTTP status (required)
     * @param reason the associated reason (optional)
     * @param cause the nested exception (optional)
     */
    public RestErrorMessage(HttpStatus status, String reason, Throwable cause) {
        super(status, reason, cause);
        this.errorCode = null;
        this.errorLink = null;
        this.errorId = null;
    }

    /**
     * Constructor with status, reason, cause, and additional error details.
     *
     * @param status the HTTP status (required)
     * @param reason the associated reason (optional)
     * @param cause the nested exception (optional)
     * @param errorCode application error code (optional)
     * @param errorLink error link (optional)
     * @param errorId error ID (optional)
     */
    public RestErrorMessage(HttpStatus status, String reason, Throwable cause,
                            String errorCode, String errorLink, String errorId) {
        super(status, reason, cause);
        this.errorCode = errorCode;
        this.errorLink = errorLink;
        this.errorId = errorId;
    }

    public String getErrorCode() {
        return errorCode;
    }

    public String getErrorLink() {
        return errorLink;
    }

    public String getErrorId() {
        return errorId;
    }
}
