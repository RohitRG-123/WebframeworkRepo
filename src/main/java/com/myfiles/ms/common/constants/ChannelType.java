package com.myfiles.ms.common.constants;

/**
 * Expected ChannelType for consumer apps.
 * 
 * Initial identified enum list which can be updated or added going ahead as per use-case.
 * 
 * @author ROHAN
 */
public enum ChannelType {
    
    MOBILE("MOBILE"),
    WEB("WEB"),
    TABLET("TABLET");  // Example additional types, add/remove as per requirement

    // Hold the constant property
    private final String val;

    ChannelType(String val) {
        this.val = val;
    }

    public String getVal() {
        return this.val;
    }
}
