package com.myfiles.ms.common.exception;

import lombok.Getter;

/**
 * This exception is thrown whenever a resource is not available.
 * 
 * @author ROHAN
 */
@Getter
public class ResourceNotFoundException extends RuntimeException {

    private static final long serialVersionUID = 437199107326301636L;

    /**
     * Error code for message text.
     */
    private final String errorCode;

    /**
     * Args for message text placeholder.
     */
    private final Object[] args;

    /**
     * Constructs an exception with error code, message, and args.
     *
     * @param errorCode the error code
     * @param message the exception message
     * @param args arguments for message placeholders
     */
    public ResourceNotFoundException(String errorCode, String message, Object[] args) {
        super(message);
        this.errorCode = errorCode;
        this.args = args;
    }

    
} 
