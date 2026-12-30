package com.shop.product.payment;

import java.math.BigDecimal;

public interface PaymentGateway {

    void pay(BigDecimal amount);

}
