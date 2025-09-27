package com.labs.saga.payment.adapter.in.api;

import com.labs.saga.payment.adapter.in.api.dto.PaymentRequest;
import com.labs.saga.payment.application.usecase.ProcessPaymentUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final ProcessPaymentUseCase processPaymentUseCase;

    public PaymentController(ProcessPaymentUseCase processPaymentUseCase) {
        this.processPaymentUseCase = processPaymentUseCase;
    }

    @PostMapping("/process")
    public ResponseEntity<Void> processPayment(@Valid @RequestBody PaymentRequest request, @RequestHeader("X-Request-ID") String xRequestId) {
        processPaymentUseCase.execute(request, xRequestId);

        return ResponseEntity.accepted()
            .build();
    }

}
