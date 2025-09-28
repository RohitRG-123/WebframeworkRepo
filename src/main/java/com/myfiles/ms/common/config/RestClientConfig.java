package com.myfiles.ms.common.config;

import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;

import javax.net.ssl.SSLContext;

import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClientBuilder;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManager;
import org.apache.hc.client5.http.socket.ConnectionSocketFactory;
import org.apache.hc.client5.http.socket.PlainConnectionSocketFactory;
import org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory;
import org.apache.hc.core5.http.config.Registry;
import org.apache.hc.core5.http.config.RegistryBuilder;
import org.apache.hc.core5.ssl.SSLContextBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

/**
 * Configuration for RestTemplate with disabled SSL checks.
 * @author ROHAN
 */
@Configuration
public class RestClientConfig {

	@Primary
	@Bean("restClient")
	public RestTemplate restTemplate() throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
		RestTemplate restTemplate = new RestTemplate();
		ClientHttpRequestFactory requestFactory = disabledSslHttpClient();
		restTemplate.setRequestFactory(requestFactory);
		return restTemplate;
	}

	private ClientHttpRequestFactory disabledSslHttpClient()
			throws KeyStoreException, NoSuchAlgorithmException, KeyManagementException {
		// Build SSL context that trusts all certificates
		SSLContext sslContext = SSLContextBuilder.create()
				.loadTrustMaterial((X509Certificate[] chain, String authType) -> true).build();

		// Create socket factory registry
		Registry<ConnectionSocketFactory> socketRegistry = RegistryBuilder.<ConnectionSocketFactory>create()
				.register("https", new SSLConnectionSocketFactory(sslContext))
				.register("http", new PlainConnectionSocketFactory()).build();

		// Build HttpClient with custom connection manager
		CloseableHttpClient httpClient = HttpClientBuilder.create()
				.setConnectionManager(new PoolingHttpClientConnectionManager(socketRegistry))
				.setConnectionManagerShared(true).build();

		return new HttpComponentsClientHttpRequestFactory(httpClient);
	}
}
