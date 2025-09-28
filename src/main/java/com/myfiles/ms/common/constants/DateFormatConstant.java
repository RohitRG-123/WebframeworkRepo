package com.myfiles.ms.common.constants;

/**
 * Enum to hold common date format constants.
 * @author ROHAN
 */
public enum DateFormatConstant {

    DATE_FORMAT_D_M_YYYY("d/M/yyyy"),
    DATE_FORMAT_M_D_YYYY("M/d/yyyy");

    private final String val;

    DateFormatConstant(String val) {
        this.val = val;
    }

    public String getVal() {
        return this.val;
    }
}
