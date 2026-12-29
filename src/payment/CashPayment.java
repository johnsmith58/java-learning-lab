package payment;

import java.math.BigDecimal;

public class CashPayment implements PaymentGateway{

    @Override
    public void pay(BigDecimal amount) {
        System.out.printf("Cash payment successful: %.2f%n", amount);
    }

}
