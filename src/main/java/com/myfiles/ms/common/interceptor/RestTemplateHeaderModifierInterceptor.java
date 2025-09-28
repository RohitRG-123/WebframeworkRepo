package com.myfiles.ms.common.interceptor;

import java.io.IOException;
import java.util.Map;
import java.util.StringJoiner;

import org.slf4j.MDC;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import com.myfiles.ms.common.constants.AppConstants;
import com.myfiles.ms.common.dto.RequestDTO;
import com.myfiles.ms.common.utils.CurrentCommonHeaders;

public class RestTemplateHeaderModifierInterceptor implements ClientHttpRequestInterceptor {

    @Override
    public ClientHttpResponse intercept(
            HttpRequest request, 
            byte[] body, 
            ClientHttpRequestExecution execution) throws IOException {

        HttpHeaders headers = request.getHeaders();

        // Example: If you have some RequestDto or context, fetch it
        RequestDTO requestDto = CurrentCommonHeaders.get();

        if (requestDto != null) {
            headers.set(AppConstants.HEADER_KEY_CORRELATION, requestDto.getCorrelationId());
            headers.set(AppConstants.HEADER_KEY_LOCALE, "en");
            headers.set(AppConstants.HEADER_KEY_PROXY_USER, requestDto.getProxyUser());
            headers.set(AppConstants.HEADER_KEY_ORIGIN_SOURCE, requestDto.getOriginSource().getVal());
            headers.set(AppConstants.HEADER_KEY_ORIGIN_IP, requestDto.getOriginIP());
            headers.set(AppConstants.HEADER_KEY_PRINCIPAL_NAME, requestDto.getPrincipal());

            if (requestDto.getClientRoles() != null && requestDto.getClientRoles().length > 0) {
                StringJoiner joiner = new StringJoiner(",");
                for (String role : requestDto.getClientRoles()) {
                    joiner.add(role);
                }
                headers.set(AppConstants.HEADER_KEY_CLIENT_ROLES, joiner.toString());
            }

        } else {
            // Fallback: Get headers from MDC context map
            Map<String, String> contextMap = MDC.getCopyOfContextMap();

            if (contextMap != null) {
                headers.set(AppConstants.HEADER_KEY_CORRELATION, contextMap.get(AppConstants.HEADER_KEY_CORRELATION));
                headers.set(AppConstants.HEADER_KEY_LOCALE, contextMap.get(AppConstants.HEADER_KEY_LOCALE));
                headers.set(AppConstants.HEADER_KEY_PROXY_USER, contextMap.get(AppConstants.HEADER_KEY_PROXY_USER));
                headers.set(AppConstants.HEADER_KEY_ORIGIN_SOURCE, contextMap.get(AppConstants.HEADER_KEY_ORIGIN_SOURCE));
                headers.set(AppConstants.HEADER_KEY_ORIGIN_IP, contextMap.get(AppConstants.HEADER_KEY_ORIGIN_IP));
                headers.set(AppConstants.HEADER_KEY_PRINCIPAL_NAME, contextMap.get(AppConstants.HEADER_KEY_PRINCIPAL_NAME));
                if (contextMap.get(AppConstants.HEADER_KEY_CLIENT_ROLES) != null) {
                    headers.set(AppConstants.HEADER_KEY_CLIENT_ROLES, contextMap.get(AppConstants.HEADER_KEY_CLIENT_ROLES));
                }
            }
        }

        headers.setContentType(MediaType.APPLICATION_JSON);
        return execution.execute(request, body);
    }
}
