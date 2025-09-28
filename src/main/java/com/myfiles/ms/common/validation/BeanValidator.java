package com.myfiles.ms.common.validation;

import java.util.Set;

import org.springframework.stereotype.Component;

import com.myfiles.ms.common.exception.BusinessValidationException;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import lombok.extern.slf4j.Slf4j;


/**
 * Generic class for validation that gets a validator object based on 
 * the class to be validated and performs validation.
 * 
 * Throws BusinessValidationException on validation errors.
 * 
 * @author ROHAN
 */
@Component
@Slf4j
public class BeanValidator<T> {

    /**
     * Validates the given object and throws BusinessValidationException if there are validation errors.
     *
     * @param t The object to validate
     * @param property The configuration key or property for context
     */
    public void doValidate(T t, String property) {
        log.debug("BeanValidator: doValidate Start, property = {}", property);

        Validator validator = Validation.buildDefaultValidatorFactory().getValidator();
        Set<ConstraintViolation<Object>> cvErrors = validator.validate(t);

        if (cvErrors != null && !cvErrors.isEmpty()) {
            Message message = new Message();

            for (ConstraintViolation<Object> violation : cvErrors) {
                String propertyPath = violation.getPropertyPath().toString();
                String errorMessage = violation.getMessage();
                Object invalidValue = violation.getInvalidValue();

                MessageData messageData = new MessageData(propertyPath, errorMessage, MessageType.ERROR);
                message.addMessage(messageData);

                log.debug("Validation error on property '{}': {} (Invalid value: {})", 
                          propertyPath, errorMessage, invalidValue);
            }

            if (message.getMessageDataList() != null && !message.getMessageDataList().isEmpty()) {
                log.debug("BeanValidator: doValidate End with errors, message = {}", message);
                throw new BusinessValidationException(message, "en", property);
            }
        }

        log.debug("BeanValidator: doValidate End - no validation errors");
    }
}
