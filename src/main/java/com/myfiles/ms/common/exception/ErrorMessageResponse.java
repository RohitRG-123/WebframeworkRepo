package com.myfiles.ms.common.exception;

import java.io.Serializable;
import java.util.List;

import com.myfiles.ms.common.validation.ErrorMessage;

/**
 * Class used to encapsulate the action error message which holds
 * the list of error messages after input validation.
 * 
 * @author ROHAN
 */
public class ErrorMessageResponse implements Serializable {

    private static final long serialVersionUID = 6320631191443209751L;

    /** The list of error messages after the validation. */
    private List<ErrorMessage> errorMessage;

    public List<ErrorMessage> getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(List<ErrorMessage> errorMessage) {
        this.errorMessage = errorMessage;
    }
}
