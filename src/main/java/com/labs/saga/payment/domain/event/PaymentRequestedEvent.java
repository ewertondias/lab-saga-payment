package com.labs.saga.payment.domain.event;

import java.math.BigDecimal;
import java.util.UUID;

public record PaymentRequestedEvent(UUID paymentId, UUID orderId, BigDecimal amount) {
}
