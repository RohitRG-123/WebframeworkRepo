package com.myfiles.ms.common.dto;

import java.io.Serializable;
import lombok.Data;

/**
 * DTO class for On The Lot Country details.
 * @author ROHAN
 */
@Data
public class OnTheLotCountryDTO implements Serializable {

    private static final long serialVersionUID = -8515638766526624604L;

    private Integer onTheLotCountryId;
    private String onTheLotCountryName;
    private String status;
}
