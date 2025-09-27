package com.labs.saga.payment.infrastructure.messaging;

public final class MessageHeaders {

    private MessageHeaders() {
    }

    public static final String ROUTING_KEY = "routingKey";
    public static final String X_REQUEST_ID = "X-Request-ID";

}
