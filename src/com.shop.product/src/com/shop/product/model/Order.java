package com.shop.product.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private final Customer customer;
    private final List<OrderItem> items = new ArrayList<>();

    public Order(Customer customer) {
        this.customer = customer;
    }

    public void addProduct(Product product, int quantity) {
        items.add(new OrderItem(product, quantity));
    }

    public void removeProduct(OrderItem item) {
        items.remove(item);
    }

    public List<OrderItem> getItems() {
        return List.copyOf(items);
    }

    public Customer getCustomer() {
        return customer;
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public BigDecimal totalOrderAmount() {
        return items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
