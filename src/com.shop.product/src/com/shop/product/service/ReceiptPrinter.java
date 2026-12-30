package com.shop.product.service;

import com.shop.product.model.Order;
import com.shop.product.model.OrderItem;

public class ReceiptPrinter {

    public void printer(Order order) {
        System.out.println("\n========== RECEIPT ============");

        System.out.printf(
                "Customer: %s%n",
                order.getCustomer().getName()
        );
        System.out.println("===============================");

        for (OrderItem item : order.getItems()) {
            System.out.printf(
                    "%s x %d = %.2f%n",
                    item.getProduct().getName(),
                    item.getQuantity(),
                    item.getSubtotal()
            );
        }
        System.out.println("===============================");

        System.out.printf(
                "Total: %.2f%n",
                order.totalOrderAmount()
        );
        System.out.println("===============================");

    }

}
