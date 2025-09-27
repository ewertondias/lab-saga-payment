package com.labs.saga.payment.adapter.out.stream;

import com.labs.saga.payment.infrastructure.messaging.MessageHeaders;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

@Service
public class PaymentPublisher {

    private static final Logger log = LoggerFactory.getLogger(PaymentPublisher.class);

    private final StreamBridge streamBridge;

    public PaymentPublisher(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public <T> void publishEvent(String bindingName, T payload, String routingKey, String xRequestId) {
        log.info("Publishing event to binding '{}' with routingKey '{}': {}", bindingName, routingKey, payload);

        var message = MessageBuilder.withPayload(payload)
            .setHeader(MessageHeaders.ROUTING_KEY, routingKey)
            .setHeader(MessageHeaders.X_REQUEST_ID, xRequestId)
            .build();

        streamBridge.send(bindingName, message);
    }

}
