package com.shop.product.model;

import java.math.BigDecimal;

public class Product {

    private final String name;
    private final String desc;
    private final BigDecimal price;

    public Product(
            String name,
            String desc,
            BigDecimal price
    ) {

        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if(desc == null || desc.isBlank()) {
            throw new IllegalArgumentException("Desc is required");
        }

        this.name = name;
        this.desc = desc;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " | " + price;
    }

}
