package com.shop.product.payment;

import java.math.BigDecimal;

public class CashPayment implements PaymentGateway{

    @Override
    public void pay(BigDecimal amount) {
        System.out.printf("Cash oop.oop.payment successful: %.2f%n", amount);
    }

}
