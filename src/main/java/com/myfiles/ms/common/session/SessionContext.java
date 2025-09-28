package com.myfiles.ms.common.session;

import java.io.Serializable;

/**
 * Represents the session context containing authentication status and login time.
 * @author ROHAN
 */
public class SessionContext implements Serializable {

    private static final long serialVersionUID = 3493336588278100732L;

    /**
     * This field indicates whether the authentication was successful.
     */
    private boolean authenticate;

    /**
     * Logged-in time.
     */
    private String loginTime;

    public boolean isAuthenticate() {
        return authenticate;
    }

    public void setAuthenticate(boolean authenticate) {
        this.authenticate = authenticate;
    }

    public String getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(String loginTime) {
        this.loginTime = loginTime;
    }
}
