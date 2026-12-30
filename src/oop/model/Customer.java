package oop.model;

import oop.payment.CashPayment;
import oop.payment.PaymentGateway;
import oop.service.OrderService;
import oop.service.ReceiptPrinter;

import java.math.BigDecimal;

public class Customer {

    private final String name;
    private final String email;

    public Customer(String name, String email) {

        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if(email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    //usage

    //create customer
//    Customer customer1 = new Customer("Aung", "aung@gmail.com");
//
//    //create product
//    Product laptop = new Product("Laptop", "Macbook", new BigDecimal("5000.00"));
//    Product mouse = new Product("Mouse", "Wireless mouse", new BigDecimal("5000.00"));
//
//    //create order
//    Order order = new Order(customer1);
//        order.addProduct(laptop, 2);
//        order.addProduct(mouse, 1);
//
//    PaymentGateway paymentGateway = new CashPayment();
//    ReceiptPrinter receiptPrinter = new ReceiptPrinter();
//
//    //checout
//    OrderService orderService = new OrderService(paymentGateway, receiptPrinter);
//    orderService.checkout(order);
}
