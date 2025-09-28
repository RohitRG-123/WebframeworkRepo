package com.myfiles.ms.common.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import org.apache.commons.lang3.LocaleUtils;
import org.springframework.beans.TypeMismatchException;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.myfiles.ms.common.constants.AppConstants;
import com.myfiles.ms.common.dto.ErrorMessage;
import com.myfiles.ms.common.dto.ResponseDTO;
import com.myfiles.ms.common.utils.CurrentCorrelationId;
import com.myfiles.ms.common.utils.GreenLightExceptionUtils;
import com.myfiles.ms.common.validation.Message;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * Centralized exception handler for the application.
 * 
 * Handles all common and custom exceptions and returns a ResponseDTO.
 * 
 * @author ROHAN
 */
@ControllerAdvice
@RequiredArgsConstructor
@Slf4j
public class ExceptionHandlerAdvice {

	private final MessageSource messageSource;
	private final BusinessMessageHelper businessMessageHelper;
	private final Locale locale = new Locale("en");


	@ExceptionHandler(ValidationException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public @ResponseBody ResponseDTO handleValidationException(final ValidationException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleValidationException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		return new ResponseDTO();
	}

	@ExceptionHandler(BusinessException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public @ResponseBody ResponseDTO handleBusinessException1(final BusinessException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleBusinessException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(exception.getErrorCode()).errorId(CurrentCorrelationId.get())
				.errorMessage(
						messageSource.getMessage(exception.getMessage(), exception.getArgs(), exception.getMessage(),
								LocaleUtils.toLocale(request.getHeader(AppConstants.HEADER_KEY_LOCALE))))
				.build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;

	}

	@ExceptionHandler(ResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public @ResponseBody ResponseDTO handleResourceNotFound(final ResourceNotFoundException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleResourceNotFoundException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(exception.getErrorCode()).errorId(CurrentCorrelationId.get())
				.errorMessage(
						messageSource.getMessage(exception.getMessage(), exception.getArgs(), exception.getMessage(),
								LocaleUtils.toLocale(request.getHeader(AppConstants.HEADER_KEY_LOCALE))))
				.build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;
	}

	@ExceptionHandler(TypeMismatchException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public @ResponseBody ResponseDTO handleTypeMismatchException(final TypeMismatchException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleTypeMismatchException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(exception.getErrorCode())
				.errorMessage("Invalid input '" + exception.getValue() + "'. Please Pass correct input").build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;
	}

	@ExceptionHandler(HttpMessageNotReadableException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public @ResponseBody ResponseDTO handleHttpMessageNotReadableException(
			final HttpMessageNotReadableException exception, final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleHttpMessageNotReadableException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));

		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(ExceptionConstant.JSON_PARSING_ERROR_CODE.getVal())
				.errorMessage(ExceptionConstant.JSON_PARSING_ERROR_MESSAGE.getVal()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;

	}

	@ExceptionHandler(MissingServletRequestParameterException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public @ResponseBody ResponseDTO handleMissingParams(final MissingServletRequestParameterException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleMissingParams:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(ExceptionConstant.QUERY_PARAM_MISSING_ERROR_CODE.getVal())
				.errorMessage(ExceptionConstant.QUERY_PARAM_MISSING_ERROR_CODE_SUMMARY.getVal()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;

	}

	@ExceptionHandler(Exception.class)
	@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
	public @ResponseBody ResponseDTO handleInternalServerException(final Exception exception,
			HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleInternalServerException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(ErrorCodeConstant.E00001.val()).errorId(ErrorCodeConstant.E00001.val())
				.errorMessage(ExceptionConstant.GENERAL_EXCEPTION_CODE_SUMMARY.getVal()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;

	}

	@ExceptionHandler(EventPublisherException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public @ResponseBody ResponseDTO handleEventPublisherException(final EventPublisherException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleEventPublisherException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(ErrorCodeConstant.E00002.val()).errorId(ErrorCodeConstant.E00002.val())
				.errorMessage(ExceptionConstant.ERROR_PUBLISHING_EVENT.getVal()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;

	}

	@ExceptionHandler(HttpRequestMethodNotSupportedException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public @ResponseBody ResponseDTO handleHttpRequestMethodNotSupportedException(
			HttpRequestMethodNotSupportedException exception, HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleHttpRequestMethodNotSupportedException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(ExceptionConstant.REST_METHOD_NOT_SUPPORTED_CODE.getVal())
				.errorMessage(ExceptionConstant.REST_METHOD_NOT_SUPPORTED_SUMMARY.getVal()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;

	}

	@ExceptionHandler(BusinessValidationException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public @ResponseBody ResponseDTO handleBusinessValidationException(final BusinessValidationException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleBusinessValidationException:: {}", exception.getMessage());
		return processException(exception.getMessages(), "fr", exception.getPropertyFile());
	}

	@ExceptionHandler(RestResourceNotFoundException.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	@ResponseBody
	public ResponseDTO handleRestResourceNotFound(final RestResourceNotFoundException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleRestResourceNotFoundException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		return processException(exception.getMessages(), exception.getLanguage());
	}

	private ResponseDTO processException(Message message, String language) {
		Locale lcl = null;
		if (language == null || "".equalsIgnoreCase(language.trim())) {
			lcl = locale;
		} else {
			lcl = new Locale(language);
		}
		ErrorMessageResponse actionErrorMessage = businessMessageHelper.processMessage(lcl, message);
		return convertExceptionFormat(actionErrorMessage);

	}

	private ResponseDTO processException(Message message, String language, String bundleName) {
		Locale lcl = null;
		if (language == null || "".equalsIgnoreCase(language.trim())) {
			lcl = locale;
		} else {
			lcl = new Locale(language);
		}
		ErrorMessageResponse actionErrorMessage = businessMessageHelper.processMessage(lcl, message, bundleName);
		return convertExceptionFormat(actionErrorMessage);
	}

	private ResponseDTO convertExceptionFormat(ErrorMessageResponse actionErrorMessage) {
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = new ArrayList<>();
		ErrorMessage errorMessage = null;
		for (com.myfiles.ms.common.validation.ErrorMessage errMsg : actionErrorMessage.getErrorMessage()) {
			ErrorMessage.Builder error = new ErrorMessage.Builder();
			error.errorCode(errMsg.getErrorCode()).errorId(errMsg.getErrorId()).errorMessage(errMsg.getErrorMessage())
					.errorType(errMsg.getErrorType()).errorLink(errMsg.getErrorLink()).build();
			errorMessages.add(errorMessage);
		}
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;
	}

	@ExceptionHandler(SystemException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public @ResponseBody ResponseDTO handleSystemException(final SystemException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleSystemException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorCode(exception.getErrorCode()).errorId(CurrentCorrelationId.get())
				.errorMessage(
						messageSource.getMessage(exception.getMessage(), exception.getArgs(), exception.getMessage(),
								LocaleUtils.toLocale(request.getHeader(AppConstants.HEADER_KEY_LOCALE))))
				.build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;

	}

	@ExceptionHandler(InvalidRoleException.class)
	@ResponseStatus(HttpStatus.FORBIDDEN)
	public @ResponseBody ResponseDTO handleInvalidRoleException(final InvalidRoleException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleInvalidRoleException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorMessage(ExceptionConstant.INVALID_ROLE_ERROR_MESSAGE.getVal()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;
	}

	@ExceptionHandler(VersionNotSupportedException.class)
	@ResponseStatus(HttpStatus.FORBIDDEN)
	public @ResponseBody ResponseDTO handleVersionNotSupportedException(final VersionNotSupportedException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleVersionNotSupportedException:: {}",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorMessage(ExceptionConstant.VERSION_NOT_SUPPORTED_MESSAGE.getVal()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;
	}

	@ExceptionHandler(MaccsClientException.class)
	@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
	public @ResponseBody ResponseDTO handleMaccsClientException(final MaccsClientException exception,
			final HttpServletRequest request) {
		log.error("ExceptionHandlerAdvice::handleMaccsClientException",
				GreenLightExceptionUtils.getStackTrace(exception));
		ResponseDTO exceptionResponse = new ResponseDTO();
		List<ErrorMessage> errorMessages = null;
		ErrorMessage errorMessage = null;
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		errorMessages = new ArrayList<>(1);
		errorMessage = error.errorMessage(exception.getMessage()).build();
		errorMessages.add(errorMessage);
		exceptionResponse.setErrorMessages(errorMessages);
		return exceptionResponse;
	}

}
