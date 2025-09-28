package com.myfiles.ms.common.exception;

import java.io.Serializable;
import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;

import org.springframework.stereotype.Component;

import com.myfiles.ms.common.validation.ErrorMessage;
import com.myfiles.ms.common.validation.Message;
import com.myfiles.ms.common.validation.MessageData;
import com.myfiles.ms.common.validation.ParamInfo;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * This class is used to process message objects passed as input and provide the
 * description, message, type as output encapsulated in ErrorMessage.
 * 
 * @author ROHAN
 */
@Component
@Getter
@NoArgsConstructor
@Slf4j
public class BusinessMessageHelper implements Serializable {

	private static final long serialVersionUID = 8216100855058251606L;

	/** Property file name that holds message text for error code */
	private String messageBundleResource = "framework.common.messages";

	public ErrorMessageResponse processMessage(Locale locale, Message message) {
		return processMessage(locale, message, messageBundleResource);
	}

	public ErrorMessageResponse processMessage(String messageBundleResource, Locale locale, Message message) {
		this.messageBundleResource = messageBundleResource;
		return processMessage(locale, message, this.messageBundleResource);
	}

	public ErrorMessageResponse processMessage(Locale locale, Message message, String bundleName) {
		ErrorMessageResponse errorMessageResponse = new ErrorMessageResponse();
		List<ErrorMessage> errorMessages = new LinkedList<>();

		if (message != null && message.getMessageDataList() != null && !message.getMessageDataList().isEmpty()) {
			ResourceBundle bundle = loadResourceBundle(locale, bundleName);
			for (MessageData messageData : message.getMessageDataList()) {
				String strMessage = messageData.getMessageKey();
				try {
					strMessage = bundle.getString(messageData.getMessageKey());
				} catch (Exception e) {
					log.error("Error message not defined for node: {}", messageData.getMessageKey());
				}

				List<String> newParamList = getMessageParams(locale, messageData, bundleName);
				if (newParamList != null && !newParamList.isEmpty()) {
					strMessage = MessageFormat.format(strMessage, newParamList.toArray());
				}

				populateMessage(errorMessages, messageData, strMessage);
			}
			errorMessages.addAll(errorMessages);
		}
		if (!errorMessages.isEmpty())
			errorMessageResponse.setErrorMessage(errorMessages);
		return errorMessageResponse;
	}

	private void populateMessage(List<ErrorMessage> errorMessages, MessageData messageData, String strMessage) {
		ErrorMessage.Builder error = new ErrorMessage.Builder();
		ErrorMessage errorMessage = error.errorType(messageData.getMessageType().getVal()).errorMessage(strMessage)
				.errorCode(messageData.getMessageKey()).errorId(messageData.getPropertyName()).build();

		errorMessages.add(errorMessage);
	}

	private ResourceBundle loadResourceBundle(Locale locale, String bundleName) {
		ResourceBundle bundle = null;
		try {
			if (bundleName != null && !bundleName.isBlank()) {
				bundle = ResourceBundle.getBundle(bundleName, locale);
			} else {
				bundle = ResourceBundle.getBundle(messageBundleResource, locale);
			}
		} catch (Exception e) {
			log.error("ERROR IN LOADING Resource Bundle ()", e);
			throw new PropertyFileLoadingException("ERROR IN LOADING ResourceBundle ()", e);
		}
		return bundle;
	}

	private List<String> getMessageParams(Locale locale, MessageData msgData, String bundleName) {
		List<String> paramList = new ArrayList<>();
		if (locale != null && bundleName != null) {
			ResourceBundle paramBundle = ResourceBundle.getBundle(bundleName, locale);
			for (ParamInfo paramInfo : msgData.getParams()) {
				populateMessageParam(paramList, paramBundle, paramInfo);
			}
		}
		return paramList;
	}

	private void populateMessageParam(List<String> paramList, ResourceBundle bundle, ParamInfo paramInfo) {
		if (paramInfo.getValues() != null && !paramInfo.getValues().isEmpty()) {
			paramList.add(getParamValues(paramInfo.getValues()));
		} else if (paramInfo.getValue() != null) {
			paramList.add(paramInfo.getValue());
		} else if (paramInfo.getKey() != null) {
			try {
				if (isStringNotNull(paramInfo.getKey())) {
					paramList.add(bundle.getString(paramInfo.getKey()));
				}
			} catch (Exception e) {
				paramList.add(paramInfo.getKey());
			}
		} else if (paramInfo.getKeys() != null && !paramInfo.getKeys().isEmpty()) {
			paramList.add(getValuesForKeys(paramInfo.getKeys(), bundle));
		}
	}

	private String getValuesForKeys(List<String> list, ResourceBundle bundle) {
		StringBuilder buffer = new StringBuilder();
		for (String str : list) {
			try {
				if (isStringNotNull(str)) {
					buffer.append(bundle.getString(str));
				}
			} catch (Exception e) {
				buffer.append(str);
			}
			buffer.append(",");
		}
		if (buffer.length() > 1) {
			buffer.delete(buffer.length() - 1, buffer.length());
		}
		return buffer.toString();
	}

	private String getParamValues(List<String> list) {
		StringBuilder buffer = new StringBuilder();
		for (String str : list) {
			if (isStringNotNull(str)) {
				buffer.append(str);
				buffer.append(",");
			}
		}
		if (buffer.length() > 1) {
			buffer.delete(buffer.length() - 1, buffer.length());
		}
		return buffer.toString();
	}

	private boolean isStringNotNull(String str) {
		return str != null && !str.trim().isEmpty();
	}
}
