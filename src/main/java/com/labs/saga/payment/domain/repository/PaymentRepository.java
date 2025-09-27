package com.labs.saga.payment.domain.repository;

import com.labs.saga.payment.domain.model.Payment;

public interface PaymentRepository {

    Payment save(Payment payment);

}
