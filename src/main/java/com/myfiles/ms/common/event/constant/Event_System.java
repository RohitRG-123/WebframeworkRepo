package com.myfiles.ms.common.event.constant;

public enum Event_System {

    CONSUMERPROF("CONSUMERPROF"),
    AUTH_SERVER("AUTHSERVER"),
    CONSUMERPREF("CONSUMERPREF"),
    CONSUMERLOYALTY("CONSUMERLOYALTY");

    private final String type;

    Event_System(String type) {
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
