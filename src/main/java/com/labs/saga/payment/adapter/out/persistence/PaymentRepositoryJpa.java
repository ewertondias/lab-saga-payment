package com.labs.saga.payment.adapter.out.persistence;

import com.labs.saga.payment.domain.model.Payment;
import com.labs.saga.payment.domain.repository.PaymentRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PaymentRepositoryJpa extends PaymentRepository, JpaRepository<Payment, UUID> {
}
