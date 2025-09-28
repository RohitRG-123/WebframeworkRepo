package com.myfiles.ms.common.security;

import org.springframework.stereotype.Component;

import com.myfiles.ms.common.authorization.AuthInfo;
import com.myfiles.ms.common.exception.InvalidRoleException;

/**
 * Utility class for TDP role-based permission utils.
 * @author ROHAN
 */
@Component
public final class PermissionUtils {

    // Private constructor to prevent instantiation
    private PermissionUtils() {
        // Utility class
    }

    /**
     * Checks if the logged-in user has the permission to access the API.
     * 
     * @param authInfo the authorization info object
     * @param accessPermission the required permission
     * @return true if user has permission, otherwise throws InvalidRoleException
     */
    public static boolean isActionAllowed(AuthInfo authInfo, String accessPermission) {
        boolean flag = false;

        if (authInfo != null && authInfo.getUserProfileAuthDTO() != null) {
            for (String permission : authInfo.getUserProfileAuthDTO().getPermissions()) {
                if (accessPermission.equalsIgnoreCase(permission.trim())) {
                    flag = true;
                    break;
                }
            }
        }

        if (!flag) {
            throw new InvalidRoleException();
        }

        return flag;
    }
}
