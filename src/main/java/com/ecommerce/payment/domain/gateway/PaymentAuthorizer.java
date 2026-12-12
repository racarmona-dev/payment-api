package com.ecommerce.payment.domain.gateway;

import java.math.BigDecimal;

/** Porta de saída para a adquirente que autoriza ou recusa o pagamento. */
public interface PaymentAuthorizer {

    boolean authorize(Long orderId, BigDecimal amount);
}
