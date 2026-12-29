package oop.payment;

import java.math.BigDecimal;

public interface PaymentGateway {

    void pay(BigDecimal amount);

}
