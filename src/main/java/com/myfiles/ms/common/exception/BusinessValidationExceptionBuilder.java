package com.myfiles.ms.common.exception;

import java.io.Serializable;

import com.myfiles.ms.common.validation.Message;
import com.myfiles.ms.common.validation.MessageData;
import com.myfiles.ms.common.validation.MessageType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Class used to encapsulate the message String, type, and summary. This will
 * display to user as a warning, success, or error.
 * 
 * @author ROHAN
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
public class BusinessValidationExceptionBuilder implements Serializable {

	private static final long serialVersionUID = 8032118104883700919L;

	// Error code of the response
	private String errorCode;

	// Error cause
	private String fieldName;

//    Error Message
	private MessageType errorType;

	private Object[] args;

	public BusinessValidationExceptionBuilder(Builder builder) {
		super();
		this.errorCode = builder.getErrorCode();
		this.fieldName = builder.getFieldName();
		this.errorType = builder.getErrorType();
		this.args = builder.getArgs();
	}

	/**
	 * Builder class for BusinessValidationExceptionBuilder
	 */
	public static class Builder {

		private String errorCode;
		private String fieldName;
		private MessageType errorType;
		private Object[] args;

		public Builder() {
		}

		public Builder errorCode(String errorCode) {
			this.errorCode = errorCode;
			return this;
		}

		public Builder fieldName(String fieldName) {
			this.fieldName = fieldName;
			return this;
		}

		public Builder errorType(MessageType errorType) {
			this.errorType = errorType;
			return this;
		}

		public Builder args(Object[] args) {
			this.args = args;
			return this;
		}

		public void setErrorCode(String errorCode) {
			this.errorCode = errorCode;
		}

		public void setFieldName(String fieldName) {
			this.fieldName = fieldName;
		}

		public void setErrorType(MessageType errorType) {
			this.errorType = errorType;
		}

		public void setArgs(Object[] args) {
			this.args = args;
		}

		public String getErrorCode() {
			return errorCode;
		}

		public String getFieldName() {
			return fieldName;
		}

		public MessageType getErrorType() {
			return errorType;
		}

		public Object[] getArgs() {
			return args;
		}

		public BusinessValidationException build() {
			Message message = new Message();
			MessageData messageData = new MessageData(fieldName, errorCode, errorType, args);
			message.addMessage(messageData);
			return new BusinessValidationException(message);
		}
	}
}
