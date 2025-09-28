package com.myfiles.ms.common.dto;

import java.io.Serializable;

import lombok.Data;

/**
 * This class holds user preferences related to date and time formats.
 * @author ROHAN
 */
@Data
public class UserPreferencesDTO implements Serializable {

    private static final long serialVersionUID = -4474208885939336438L;

    private Integer userProfileSettingsId;
    private Integer emailCreditAppin;
    private Integer emailCompany;

    private TimeZoneSettingDTO timeZoneSetting;
    private OnTheLotCountryDTO onTheLotCountry;
    private TempUnitSettingsDTO tempUnitSettings;
    private TimeFormatSettingsDTO timeFormatSettings;
    private DateFormatSettingsDTO dateFormatSettings;
    private CalendarFormatSettingsDTO calenderFormatSettings;
}
