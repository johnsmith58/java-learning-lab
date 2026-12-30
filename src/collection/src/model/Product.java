package collection.src.model;

import java.math.BigDecimal;

public class Product {

    private final int id;
    private final String name;
    private final BigDecimal price;

    public Product(int id, String name, BigDecimal price) {
        if(id <= 0) {
            throw new IllegalArgumentException("Invalid ID");
        }
        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }
        if(price == null || price.signum() < 0) {
            throw new IllegalArgumentException("Invalid price");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + price;
    }

}
