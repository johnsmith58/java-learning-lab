import model.Customer;
import model.Order;
import model.Product;
import payment.CashPayment;
import payment.PaymentGateway;
import service.OrderService;
import service.ReceiptPrinter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        //create customer
        Customer customer1 = new Customer("Aung", "aung@gmail.com");

        //create product
//        List<Product> products = List.of(
//                new Product("Product1", "Product1 Desc", 120.00),
//                new Product("Product2", "Product2 Desc", 140.00)
//        );
        Product laptop = new Product("Laptop", "Macbook", new BigDecimal("5000.00"));
        Product mouse = new Product("Mouse", "Wireless mouse", new BigDecimal("5000.00"));

        //create order
        Order order = new Order(customer1);
        order.addProduct(laptop, 2);
        order.addProduct(mouse, 1);

        PaymentGateway paymentGateway = new CashPayment();
        ReceiptPrinter receiptPrinter = new ReceiptPrinter();

        OrderService orderService = new OrderService(paymentGateway, receiptPrinter);

        orderService.checkout(order);
    }
}