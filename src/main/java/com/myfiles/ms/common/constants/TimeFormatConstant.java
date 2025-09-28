package com.myfiles.ms.common.constants;

/**
 * This enum represents the different time format constants.
 * @author ROHAN
 */
public enum TimeFormatConstant {

    HOURS_12H("12h"),
    HOURS_24H("24h");

    private final String val;

    TimeFormatConstant(String val) {
        this.val = val;
    }

    public String getVal() {
        return this.val;
    }
}
