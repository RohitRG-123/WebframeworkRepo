package com.myfiles.ms.common.dto;

import java.io.Serializable;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * This class contains the response properties.
 * @author ROHAN
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDTO implements Serializable {

    private static final long serialVersionUID = -5526598299476914655L;

    // This field is to hold the status
    private boolean success;

    // This field is to hold the message (success or failure)
    private String message;

    // This field is to hold a list of error messages
    private List<ErrorMessage> errorMessages;

    public ResponseDTO(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
