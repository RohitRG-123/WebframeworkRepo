package com.myfiles.ms.common.event.publisher;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;

import com.myfiles.ms.common.exception.EventPublisherException;
import com.myfiles.ms.common.utils.JsonUtil;

import io.awspring.cloud.sqs.operations.SqsTemplate;

/**
 * This class consists of methods to publish an event in the SQS queue.
 * 
 *@author ROHAN
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class EventPublisher {

    @Value("${sqs.queue.base.endpoint}")
    private String baseSqsEndPoint;

    private final SqsTemplate sqsTemplate;

    /**
     * This method accepts the target queue name and the message object.
     * It builds the final queue endpoint, converts the message to JSON,
     * and uses SqsTemplate to publish it to the SQS queue.
     *
     * @param queueName name of the target SQS queue
     * @param msg       message object to publish
     */
    public void publish(String queueName, Object msg) {
        try {
            String message = JsonUtil.convertToJson(msg);
            log.info("EventPublisher: Publish Start - message: {}", message);

            sqsTemplate.send(
                buildSqsEndPoint(queueName),
                MessageBuilder.withPayload(message).build()
            );

            log.info("EventPublisher: Publish End");
        } catch (Exception e) {
            log.error("Exception while publishing the event", e);
            throw new EventPublisherException("Exception while publishing the event", e);
        }
    }

    /**
     * Builds the SQS endpoint URL by appending the queue name to the base URL.
     *
     * @param queueName name of the target SQS queue
     * @return complete SQS endpoint URL
     */
    private String buildSqsEndPoint(String queueName) {
        log.debug("EventPublisher: buildSqsEndPoint Start");
        String endpoint = baseSqsEndPoint + queueName;
        log.debug("EventPublisher: buildSqsEndPoint End - endpoint: {}", endpoint);
        return endpoint;
    }
}
