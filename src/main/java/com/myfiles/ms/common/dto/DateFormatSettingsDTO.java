package com.myfiles.ms.common.dto;

import java.io.Serializable;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

/**
 * DTO class for Date format settings.
 * @author ROHAN
 */
@Getter
@Setter
@Data
public class DateFormatSettingsDTO implements Serializable {

    private static final long serialVersionUID = 562337839134434014L;

    private Integer dateFormatId;
    private String dateFormat;
}
