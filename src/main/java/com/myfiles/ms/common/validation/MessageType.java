package com.myfiles.ms.common.validation;

/**
 * Enum to hold all available message types.
 * 
 * @author ROHAN
 */
public enum MessageType {
    
    // Constant to indicate that the type of the message is Error
    ERROR("ERROR"),
    
    // Constant to indicate that the type of the message is Warning
    WARNING("WARNING"),
    
    // Constant to indicate that the type of the message is Information
    INFO("INFO"),
    
    // Constant to indicate that the type of message is Confirmation
    CONFIRMATION("CONFIRMATION");

    // Holds the string representation of the type
    private final String val;

    MessageType(String val) {
        this.val = val;
    }

    public String getVal() {
        return val;
    }
}
