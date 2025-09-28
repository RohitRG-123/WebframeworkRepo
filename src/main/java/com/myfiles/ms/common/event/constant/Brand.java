package com.myfiles.ms.common.event.constant;


public enum Brand {

    PANERA("WB");

    private final String type;

    Brand(String type) {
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
