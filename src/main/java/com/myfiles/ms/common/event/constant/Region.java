package com.myfiles.ms.common.event.constant;

public enum Region {

    US("US"),
    CA("CA");

    private final String type;

    Region(String type) {
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return type;
    }
}
