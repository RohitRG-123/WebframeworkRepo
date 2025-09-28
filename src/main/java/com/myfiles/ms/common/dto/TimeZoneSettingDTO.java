package com.myfiles.ms.common.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO class for Timezone settings
 * @author ROHAN
 */
@Getter
@Setter

public class TimeZoneSettingDTO implements Serializable {

    private static final long serialVersionUID = 5623378391344340141L;

    private Integer timezoneSettingId;
    private String value;
    private String label;
    private Integer orderFor;
}
