package com.ecommerce.payment.domain.exception;

public class PaymentNotFoundException extends RuntimeException {

    public PaymentNotFoundException(Long id) {
        super("Pagamento %d não encontrado".formatted(id));
    }
}
