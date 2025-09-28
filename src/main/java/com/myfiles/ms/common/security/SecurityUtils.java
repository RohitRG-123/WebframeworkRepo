package com.myfiles.ms.common.security;

import java.util.List;

import com.myfiles.ms.common.constants.AppConstants;
import com.myfiles.ms.common.dto.RequestDTO;
import com.myfiles.ms.common.utils.CurrentCommonHeaders;

/**
 * Utility class for Spring Security.
 * @author ROHAN
 */
public final class SecurityUtils {

    // Private constructor to prevent instantiation
    private SecurityUtils() {
        // Utility class
    }

    /**
     * Get the login of the current user.
     *
     * @return the login of the current user
     */
    public static String getCurrentUserLogin() {
        RequestDTO requestDto = CurrentCommonHeaders.get();
        if (requestDto == null) {
            return null;
        }

        if (requestDto.getProxyUser() != null) {
            return requestDto.getProxyUser();
        } else if (requestDto.getOriginSource() != null) {
            return requestDto.getOriginSource().name();
        }

        return null;
    }

    /**
     * Check if the roles contain admin or super user role.
     *
     * @param roles list of user roles
     * @return true if admin or super user role is present
     */
    public static boolean isAdmin(List<String> roles) {
        if (roles == null) {
            return false;
        }

        return roles.contains(AppConstants.ROLE_ADMIN) ||
               roles.contains(AppConstants.ROLE_SUPER_USER);
    }
}
