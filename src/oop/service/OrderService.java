package oop.service;

import oop.model.Order;
import oop.payment.PaymentGateway;

import java.util.Objects;

public class OrderService {

    PaymentGateway paymentGateway;
    ReceiptPrinter receiptPrinter;

    public OrderService(PaymentGateway paymentGateway, ReceiptPrinter receiptPrinter) {
        this.paymentGateway = Objects.requireNonNull(paymentGateway);
        this.receiptPrinter = Objects.requireNonNull(receiptPrinter);
    }

    public void checkout(Order order) {
        Objects.requireNonNull(order);

        if(order.isEmpty()) {
            throw new IllegalArgumentException("Cannot checkout an empty order");
        }

        paymentGateway.pay(order.totalOrderAmount());
        receiptPrinter.printer(order);
    }
}
