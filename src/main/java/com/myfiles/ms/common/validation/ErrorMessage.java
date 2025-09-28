package com.myfiles.ms.common.validation;

import java.io.Serializable;

/**
 * Class used to encapsulate the message string, type, and summary which will
 * display to the user as a warning, success, or error.
 * 
 * @author ROHAN
 */
public class ErrorMessage implements Serializable {

	private static final long serialVersionUID = 1032118104683700919L;

	// Error code of the response
	private String errorCode;

	// Error type or cause
	private String errorType;

	// Error summary / message
	private String errorMessage;

	// Error link of the validation response
	private String errorLink;

	// Error ID of the validation response
	private String errorId;

	// Default constructor
	public ErrorMessage() {
	}

	// Builder constructor
	public ErrorMessage(Builder builder) {
		super();
		this.errorCode = builder.errorCode;
		this.errorType = builder.errorType;
		this.errorMessage = builder.errorMessage;
		this.errorLink = builder.errorLink;
		this.errorId = builder.errorId;
	}

	// Getters
	public String getErrorCode() {
		return errorCode;
	}

	public String getErrorType() {
		return errorType;
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public String getErrorLink() {
		return errorLink;
	}

	public String getErrorId() {
		return errorId;
	}

	// Setters (optional, if mutability is desired)
	public void setErrorType(String errorType) {
		this.errorType = errorType;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}

	public void setErrorLink(String errorLink) {
		this.errorLink = errorLink;
	}

	public void setErrorId(String errorId) {
		this.errorId = errorId;
	}

	// Builder pattern
	public static class Builder {
		private String errorCode;
		private String errorType;
		private String errorMessage;
		private String errorLink;
		private String errorId;

		public Builder() {
		}

		public ErrorMessage build() {
			return new ErrorMessage(this);
		}

		public String getErrorCode() {
			return errorCode;
		}

		public void setErrorCode(String errorCode) {
			this.errorCode = errorCode;
		}

		public String getErrorType() {
			return errorType;
		}

		public void setErrorType(String errorType) {
			this.errorType = errorType;
		}

		public String getErrorMessage() {
			return errorMessage;
		}

		public void setErrorMessage(String errorMessage) {
			this.errorMessage = errorMessage;
		}

		public String getErrorLink() {
			return errorLink;
		}

		public void setErrorLink(String errorLink) {
			this.errorLink = errorLink;
		}

		public String getErrorId() {
			return errorId;
		}

		public void setErrorId(String errorId) {
			this.errorId = errorId;
		}

		public Builder errorCode(String errorCode) {
			this.errorCode = errorCode;
			return this;
		}

		public Builder errorType(String errorType) {
			this.errorType = errorType;
			return this;
		}

		public Builder errorMessage(String errorMessage) {
			this.errorMessage = errorMessage;
			return this;
		}

		public Builder errorLink(String errorLink) {
			this.errorLink = errorLink;
			return this;
		}

		public Builder errorId(String errorId) {
			this.errorId = errorId;
			return this;
		}

	}

	

	

}
