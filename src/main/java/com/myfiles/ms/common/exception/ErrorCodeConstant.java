package com.myfiles.ms.common.exception;

/**
 * This class lists out the constants to be used for error codes.
 * 
 * @author ROHAN
 */
public enum ErrorCodeConstant {

    E00001("E00001"),
    E00002("E00002");

    private final String value;

    ErrorCodeConstant(String val) {
        this.value = val;
    }

    public String val() {
        return value;
    }
}
