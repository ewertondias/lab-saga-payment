package com.labs.saga.payment.application.assembler;

import com.labs.saga.payment.adapter.in.api.dto.PaymentRequest;
import com.labs.saga.payment.domain.event.PaymentRequestedEvent;
import com.labs.saga.payment.domain.model.Payment;

public class PaymentAssembler {

    private PaymentAssembler() {
    }

    public static Payment toDomain(PaymentRequest request) {
        return new Payment(request.orderId(), request.amount());
    }

    public static PaymentRequestedEvent toEvent(Payment paymentRequested) {
        return new PaymentRequestedEvent(paymentRequested.getId(), paymentRequested.getOrderId(), paymentRequested.getAmount());
    }

}
