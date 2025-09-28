package com.myfiles.ms.common.filter;

import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.myfiles.ms.common.cache.CachingService;
import com.myfiles.ms.common.constants.AppConstants;
import com.myfiles.ms.common.utils.APIWhitelist;
import com.myfiles.ms.common.utils.CurrentCorrelationId;

/**
 * 
 * @author ROHAN
 */

@Slf4j
@Component
@Order(1)
@RequiredArgsConstructor
public class AuthorizationFilter implements Filter {

	@Value("${spring.application.name}")
	private String appName;

	@Value("${spring.application.short-name}")
	private String appNameShort;

	private final CachingService<String> cachingService;

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		try {
			if (request instanceof HttpServletRequest httpRequest
					&& response instanceof HttpServletResponse httpResponse) {
				String requestAPI = httpRequest.getRequestURI();
				log.info("AuthorizationFilter requestAPI: {}", requestAPI);

				boolean isWhitelist = Arrays.stream(APIWhitelist.getArray()).anyMatch(api -> api.equals(requestAPI));

				if (isWhitelist) {
					populateMDC(httpRequest);
					chain.doFilter(request, response);
					return;
				}

				String authorizationToken = httpRequest.getHeader(AppConstants.AUTHORIZATION);
				if (authorizationToken == null) {
					handleInvalidSession(httpResponse);
					return;
				}

				if (APIWhitelist.AUTH_API.equalsIgnoreCase(requestAPI)) {
					String token = cachingService.get(authorizationToken, String.class);
					if (token == null) {
						handleInvalidSession(httpResponse);
						return;
					}
				}

				populateMDC(httpRequest);
				chain.doFilter(request, response);
			}
		} finally {
			MDC.clear();
		}
	}

	private void populateMDC(HttpServletRequest httpRequest) {
		try {
			String correlationId = getOrGenerateCorrelationId(
					httpRequest.getHeader(AppConstants.HEADER_KEY_CORRELATION));
			MDC.put(AppConstants.HEADER_KEY_CORRELATION, correlationId);
			MDC.put("HostName", InetAddress.getLocalHost().getHostName());
			MDC.put("ServiceName", appName);
			MDC.put(AppConstants.HEADER_KEY_LOCALE, "en");
			MDC.put(AppConstants.HEADER_KEY_PROXY_USER, httpRequest.getHeader(AppConstants.HEADER_KEY_PROXY_USER));
			MDC.put(AppConstants.HEADER_KEY_ORIGIN_SOURCE,
					httpRequest.getHeader(AppConstants.HEADER_KEY_ORIGIN_SOURCE));
			MDC.put(AppConstants.HEADER_KEY_CLIENT_ROLES, httpRequest.getHeader(AppConstants.HEADER_KEY_CLIENT_ROLES));
			MDC.put(AppConstants.HEADER_KEY_ORIGIN_IP, httpRequest.getHeader(AppConstants.HEADER_KEY_ORIGIN_IP));
			MDC.put(AppConstants.HEADER_KEY_PRINCIPAL_NAME,
					httpRequest.getHeader(AppConstants.HEADER_KEY_PRINCIPAL_NAME));

			// Optionally set other common headers in a RequestDto if needed
			// setCommonHeaders(httpRequest);
		} catch (IllegalArgumentException | UnknownHostException e) {
			log.error("AuthorizationFilter populateMDC exception: {}", e.getMessage(), e);
		}
	}

	private String getOrGenerateCorrelationId(String correlationIdHeader) {
		String correlationId;
		if (correlationIdHeader != null && !correlationIdHeader.isEmpty()) {
			correlationId = correlationIdHeader;
		} else {
			correlationId = appName + "-" + UUID.randomUUID();
		}
		CurrentCorrelationId.set(correlationId);
		return correlationId;
	}

	private void handleInvalidSession(HttpServletResponse httpResponse) throws IOException {
		Map<String, Object> responseMap = Map.of("message", "UNAUTHORIZED");
		String responseBody = new ObjectMapper().writeValueAsString(responseMap);
		httpResponse.setContentType("application/json");
		httpResponse.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
		httpResponse.getWriter().write(responseBody);
	}

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {
		// No initialization needed
	}

	@Override
	public void destroy() {
		// Cleanup resources if necessary
	}
}
