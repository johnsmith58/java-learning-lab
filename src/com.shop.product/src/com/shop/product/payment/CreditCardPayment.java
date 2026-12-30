package com.shop.product.payment;

import java.math.BigDecimal;

public class CreditCardPayment implements PaymentGateway{

    @Override
    public void pay(BigDecimal amount) {
        System.out.printf("Credit card oop.oop.payment successful: %.2f%n", amount);
    }
}
