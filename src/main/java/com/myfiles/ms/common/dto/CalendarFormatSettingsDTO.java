package com.myfiles.ms.common.dto;

import java.io.Serializable;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO class for Calendar format settings.
 * 
 * @author ROHAN
 */
@Getter
@Setter
@Data
public class CalendarFormatSettingsDTO implements Serializable {

    private static final long serialVersionUID = 562337839134434014L;

    private Integer calendarFormatId;
    private String calendarFormat;
}
