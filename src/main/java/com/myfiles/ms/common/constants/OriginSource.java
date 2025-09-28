package com.myfiles.ms.common.constants;

/**
 * Expected Origin Source for consumer apps.
 * 
 * Initial identified enum list which can be updated or added going ahead as per use-case.
 * 
 * @author ROHAN
 */
public enum OriginSource {

    WWW("www"),
    MOBILE_105("Mobile 105"),
    MOBILE_ANDROID("Mobile Android"),
    MOBILE_WEB("Mobile Web"),
    RETAIL_WEB("Retail Web"),
    UNK("Unknown"),
    MMB("Web");

    // Hold the constant property
    private final String val;

    OriginSource(String val) {
        this.val = val;
    }

    public String getVal() {
        return this.val;
    }

    /**
     * Get OriginSource enum by display name (case-insensitive).
     *
     * @param displayName display name to match
     * @return matching OriginSource or UNK if not found
     */
    public static OriginSource getByDisplayName(String displayName) {
        for (OriginSource value : values()) {
            if (value.val.equalsIgnoreCase(displayName)) {
                return value;
            }
        }
        return UNK;
    }
}
