package com.myfiles.ms.common.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.awspring.cloud.sqs.config.SqsMessageListenerContainerFactory;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;

/**
 * Configuration class for Amazon SQS async client and message listener factory.
 * @author ROHAN
 */
@Configuration
public class SqsConfig {

	@Value("${aws.region}")
	private String awsRegion;

	/**
	 * Build and provide the SqsAsyncClient.
	 *
	 * @return SqsAsyncClient
	 */
	@Bean
	SqsAsyncClient sqsAsyncClient() {
		return SqsAsyncClient.builder().region(Region.of(awsRegion)).build();
	}

	/**
	 * Configure SQS message listener container factory with acknowledgment mode.
	 *
	 * @return SimpleMessageListenerContainerFactory
	 */
	@Bean
	SqsMessageListenerContainerFactory<Object> defaultSqsListenerContainerFactory() {

		return SqsMessageListenerContainerFactory.builder()
				.configure(options -> options.acknowledgementMode(
						io.awspring.cloud.sqs.listener.acknowledgement.handler.AcknowledgementMode.ON_SUCCESS))
				.sqsAsyncClient(sqsAsyncClient()).build();
	}
}
