package payment;

import java.math.BigDecimal;

public class CreditCardPayment implements PaymentGateway{

    @Override
    public void pay(BigDecimal amount) {
        System.out.printf("Credit card payment successful: %.2f%n", amount);
    }
}
