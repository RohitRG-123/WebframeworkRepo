package com.myfiles.ms.common.requestHandler;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.myfiles.ms.common.authorization.AuthInfo;
import com.myfiles.ms.common.cache.CachingService;
import com.myfiles.ms.common.dto.RequestDTO;
import com.myfiles.ms.common.dto.UserProfileAuthDTO;
import com.myfiles.ms.common.exception.InvalidSessionException;
import com.myfiles.ms.common.utils.CurrentCommonHeaders;
import com.myfiles.ms.common.utils.JsonUtil;
import com.myfiles.ms.common.validation.ErrorMessage;

import lombok.extern.slf4j.Slf4j;

/**
 * Abstract class containing methods as part of the request life cycle.
 * @author ROHAN
 */
@Slf4j
public abstract class AbstractRequestHandler<T1, T2> implements RequestHandler<T1, T2> {

	@Autowired
	private CachingService<String> cachingService;

	@Override
	public T2 handler(T1 t1) {
		RequestDTO requestDto = handleCommonHeaders(t1);
		AuthInfo authInfo = doAuthorization(requestDto);
		checkRole(authInfo);
		doValidation(t1);
		return doProcess(t1, authInfo);
	}

	/**
	 * Handle common headers and populate RequestDto.
	 */
	protected RequestDTO handleCommonHeaders(T1 t1) {
		if (t1 instanceof RequestDTO) {
			RequestDTO requestDto = (RequestDTO) t1;
			RequestDTO current = CurrentCommonHeaders.get();

			if (current != null) {
				requestDto.setCorrelationId(current.getCorrelationId());
				requestDto.setLocale(current.getLocale());
				requestDto.setChannelType(current.getChannelType());
				requestDto.setOriginSource(current.getOriginSource());
				requestDto.setOriginIP(current.getOriginIP());
				requestDto.setProxyUser(current.getProxyUser());
				requestDto.setChannelName(current.getChannelName());
				requestDto.setClientRoles(current.getClientRoles());
				requestDto.setAuthorizationToken(current.getAuthorizationToken());
			}

			return requestDto;
		}
		return null;
	}

	private AuthInfo doAuthorization(RequestDTO requestDto) {
		String token = requestDto.getAuthorizationToken();
		String userProfileJson = cachingService.get(token, String.class);
		UserProfileAuthDTO userProfile = JsonUtil.convertToObject(userProfileJson, UserProfileAuthDTO.class);

		AuthInfo authInfo = AuthInfo.builder().authorizationId(token).userProfileAuthDTO(userProfile).build();

		validateSessionToken(authInfo);

		return authInfo;
	}

	private void validateSessionToken(AuthInfo authInfo) {
		UserProfileAuthDTO userProfile = authInfo.getUserProfileAuthDTO();
		if (userProfile == null || userProfile.getPermissions() == null || userProfile.getPermissions().isEmpty()) {
			log.error("AUTH OBJECT - Invalid session");
			throw invalidSessionBuilder("FOO_CODE", "FOO_TYPE");
		}
	}

	private InvalidSessionException invalidSessionBuilder(String code, String type) {
		/*
		 * ActionErrorMessage errorMessage = genericMessageHandler.doProcess(
		 * CommonConstants.COMMON_MSG.getVal(), code, type,
		 * TerritoryLocal.getLocal(TerritoryLocal.US) );
		 */
		List<ErrorMessage> errorMessage = null;
		return new InvalidSessionException(errorMessage);
	}

	protected boolean checkRole(AuthInfo authInfo) {
		// Default to true; override in subclass if role checks are needed.
		return true;
	}

	public void authorization(boolean authorization) {
		throw new UnsupportedOperationException("Not implemented");
	}

	public void filter() {
		throw new UnsupportedOperationException("Not implemented");
	}

	/**
	 * Abstract method to process the request. Must be implemented by subclasses.
	 */
	public abstract T2 doProcess(T1 t1, AuthInfo authInfo);

	public T2 doProcess(T1 t1) {
		return null;

	}
}
