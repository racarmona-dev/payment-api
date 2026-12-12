package com.ecommerce.payment.application.service;

import com.ecommerce.payment.domain.exception.PaymentNotFoundException;
import com.ecommerce.payment.domain.gateway.PaymentAuthorizer;
import com.ecommerce.payment.domain.model.Payment;
import com.ecommerce.payment.domain.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentAuthorizer paymentAuthorizer;

    public PaymentService(PaymentRepository paymentRepository, PaymentAuthorizer paymentAuthorizer) {
        this.paymentRepository = paymentRepository;
        this.paymentAuthorizer = paymentAuthorizer;
    }

    /** Idempotente por pedido: repetir a chamada devolve o pagamento já processado. */
    public Payment process(Long orderId, BigDecimal amount) {
        return paymentRepository.findByOrderId(orderId)
                .orElseGet(() -> {
                    boolean authorized = paymentAuthorizer.authorize(orderId, amount);
                    return paymentRepository.save(Payment.create(orderId, amount, authorized));
                });
    }

    public Payment findById(Long id) {
        return paymentRepository.findById(id).orElseThrow(() -> new PaymentNotFoundException(id));
    }
}
