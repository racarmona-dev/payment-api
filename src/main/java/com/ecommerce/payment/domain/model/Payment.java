package com.ecommerce.payment.domain.model;

import java.math.BigDecimal;
import java.util.Objects;

public class Payment {

    private final Long id;
    private final Long orderId;
    private final BigDecimal amount;
    private final PaymentStatus status;

    public Payment(Long id, Long orderId, BigDecimal amount, PaymentStatus status) {
        if (amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("O valor do pagamento deve ser maior que zero");
        }
        this.id = id;
        this.orderId = Objects.requireNonNull(orderId, "O pedido é obrigatório");
        this.amount = amount;
        this.status = Objects.requireNonNull(status, "O status é obrigatório");
    }

    public static Payment create(Long orderId, BigDecimal amount, boolean authorized) {
        return new Payment(null, orderId, amount, authorized ? PaymentStatus.APPROVED : PaymentStatus.DECLINED);
    }

    public Long getId() {
        return id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }
}
