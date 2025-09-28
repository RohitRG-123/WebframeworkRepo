package com.myfiles.ms.common.dto;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO class for Temp Unit settings.
 * @author ROHAN
 */
@Getter
@Setter
public class TempUnitSettingsDTO implements Serializable {

    private static final long serialVersionUID = 562337839134434014L;

    private Integer tempUnitId;
    private String tempUnit;
}
