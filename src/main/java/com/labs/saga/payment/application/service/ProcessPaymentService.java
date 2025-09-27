package com.labs.saga.payment.application.service;

import com.labs.saga.payment.adapter.in.api.dto.PaymentRequest;
import com.labs.saga.payment.adapter.out.stream.PaymentPublisher;
import com.labs.saga.payment.application.assembler.PaymentAssembler;
import com.labs.saga.payment.application.usecase.ProcessPaymentUseCase;
import com.labs.saga.payment.domain.repository.PaymentRepository;
import com.labs.saga.payment.infrastructure.messaging.RoutingKeys;
import com.labs.saga.payment.infrastructure.messaging.StreamBindings;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ProcessPaymentService implements ProcessPaymentUseCase {

    private static final Logger log = LoggerFactory.getLogger(ProcessPaymentService.class);

    private final PaymentRepository paymentRepository;
    private final PaymentPublisher publisher;

    public ProcessPaymentService(PaymentRepository paymentRepository, PaymentPublisher publisher) {
        this.paymentRepository = paymentRepository;
        this.publisher = publisher;
    }

    @Override
    public void execute(PaymentRequest request, String xRequestId) {
        log.info("Processing payment with X-Request-ID: {}", xRequestId);

        var payment = PaymentAssembler.toDomain(request);

        var paymentRequested = paymentRepository.save(payment);

        var event = PaymentAssembler.toEvent(paymentRequested);

        publisher.publishEvent(StreamBindings.PAYMENTS_OUT, event, RoutingKeys.PAYMENT_REQUESTED, xRequestId);
    }

}
