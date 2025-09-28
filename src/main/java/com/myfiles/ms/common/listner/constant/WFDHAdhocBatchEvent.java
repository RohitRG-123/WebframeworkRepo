package com.myfiles.ms.common.listner.constant;

/**
 * Enum representing WFDH Adhoc Batch Event constants.
 * @author ROHAN
 */
public enum WFDHAdhocBatchEvent {

    DOMAIN("CP"),
    SUBDOMAIN("USER"),
    EVENTNAME("WFDH-DELTA"),
    EVENTTYPE("BATCH");

    private final String value;

    WFDHAdhocBatchEvent(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
