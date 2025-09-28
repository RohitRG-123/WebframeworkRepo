package com.myfiles.ms.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * This exception is thrown whenever a business exception occurs, i.e., an exception when performing
 * an operation in the business validation.
 * 
 * @author ROHAN
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 6437199107326301638L;

    /** Error Code for exception */
    private String errorCode;

    /** Holds the array of object type */
    private Object[] args;

    /** Construct an exception with message */
    private BusinessException(final String message) {
        super(message);
    }

    /** Construct an exception with message and cause */
    private BusinessException(final String message, final Throwable cause) {
        super(message, cause);
    }

    /** Construct an exception with errorCode and message */
    private BusinessException(final String errorCode, final String message) {
        super(message);
        this.errorCode = errorCode;
    }

    /** Construct an exception with errorCode, message, and args */
    public BusinessException(final String errorCode, final String message, final Object[] args) {
        super(message);
        this.errorCode = errorCode;
        this.args = args;
    }

    /** Get instance with message */
    public static BusinessException getInstance(final String message) {
        return new BusinessException(message);
    }

    /** Get instance with message and cause */
    public static BusinessException getInstance(final String message, final Throwable cause) {
        return new BusinessException(message, cause);
    }

    /** Get instance with errorCode and message */
    public static BusinessException getInstance(final String errorCode, final String message) {
        return new BusinessException(errorCode, message);
    }
}
