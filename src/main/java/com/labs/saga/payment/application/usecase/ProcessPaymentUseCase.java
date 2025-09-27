package com.labs.saga.payment.application.usecase;

import com.labs.saga.payment.adapter.in.api.dto.PaymentRequest;

public interface ProcessPaymentUseCase {

    void execute(PaymentRequest request, String xRequestId);

}
