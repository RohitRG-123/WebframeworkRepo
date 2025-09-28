package com.myfiles.ms.common.listner.constant;

/**
 * This enum sets specific constants related to different events
 * triggered in the webshop-b2c application.
 * 
 * @author ROHAN
 */
public enum EventConstants {

    EVENT_SUB_TYPE("eventSubType"),
    EVENT_TYPE("eventType"),
    EVENT_SUB_TYPE_ERROR("Sub event doesn't match"),
    EVENT_ORIGINATING_SYSTEM("TRAN"),
    HANDLER("ROLA");

    // The value of the enum constant
    private final String val;

    EventConstants(String val) {
        this.val = val;
    }

    public String getVal() {
        return val;
    }
}
