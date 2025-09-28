package com.myfiles.ms.common.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO class for Time format settings.
 * @author ROHAN
 */
@Getter
@Setter
public class TimeFormatSettingsDTO implements Serializable {

    private static final long serialVersionUID = 562337839134434014L;

    private Integer timeFormatId;
    private String timeFormat;
}