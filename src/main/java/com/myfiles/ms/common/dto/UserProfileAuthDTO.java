package com.myfiles.ms.common.dto;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import lombok.Data;

/**
 * This class is used to hold logged in user profile information.
 * @author ROHAN
 */
@Data
public class UserProfileAuthDTO implements Serializable {

    private static final long serialVersionUID = 8109795938230444922L;

    private Integer userProfileId;
    private Integer companyId;
    private Integer userTypeId;
    private String firstName;
    private String lastName;
    private String emailAddress;
    private String contactNo;
    private Integer companyAdminInd;
    private Integer accountPayableUserInd;
    private String jobTitle;
    private Character statusActiveInd;
    private Integer createdBy;
    private Date createdDate;
    private Integer modifiedBy;
    private Date modifiedDate;
    private List<String> permissions;
    private List<String> portalType;
    private List<String> roles;
    private UserPreferencesDTO userPreferencesDTO;
}
