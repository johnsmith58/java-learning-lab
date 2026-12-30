package exception;

import java.io.IOException;

public class PaymentService {

    public void processPayment() {
        try{
            connectPaymentGateway();
        } catch (IOException e) {
            throw new PaymentFailedException(
                    "Unable to process payment",
                    e
            );
        }
    }

    public void connectPaymentGateway() throws IOException {
        throw new IOException("Connection timeout");
    }

}


//PaymentService paymentService = new PaymentService();
//
//        try {
//                paymentService.processPayment();
//        } catch (PaymentFailedException e) {
//        System.out.println(e.getMessage());
//
//        System.out.println("Original cause: " + e.getCause());
//
//        e.printStackTrace();
//        }