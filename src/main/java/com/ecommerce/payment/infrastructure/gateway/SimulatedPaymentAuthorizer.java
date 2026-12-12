package com.ecommerce.payment.infrastructure.gateway;

import com.ecommerce.payment.domain.gateway.PaymentAuthorizer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/** Simula uma adquirente: aprova valores até o limite configurado em payment.approval-limit. */
@Component
public class SimulatedPaymentAuthorizer implements PaymentAuthorizer {

    private final BigDecimal approvalLimit;

    public SimulatedPaymentAuthorizer(@Value("${payment.approval-limit}") BigDecimal approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    @Override
    public boolean authorize(Long orderId, BigDecimal amount) {
        return amount.compareTo(approvalLimit) <= 0;
    }
}
