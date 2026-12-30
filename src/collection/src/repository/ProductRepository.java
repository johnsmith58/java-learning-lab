package collection.src.repository;

import collection.src.exception.ProductNotFoundException;
import collection.src.model.Product;

import java.math.BigDecimal;
import java.sql.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    public void save(Product product) {
        Objects.requireNonNull(product);

        if(existsById(product.getId())) {
            throw new IllegalArgumentException(
                    "Product ID already exists"
            );
        }

        products.add(product);
    }

    public List<Product> findAll() {
        return List.copyOf(products);
    }

    public Product findById(int id) {
        return products.get(findIndexByIdOrThrow(id));
    }

    private Boolean existsById(int id) {
        return findIndexById(id) != -1;
    }

    public void deleteById(int id) {
        products.remove(findIndexByIdOrThrow(id));
    }

    public int count() {
        return products.size();
    }

    public void update(Product product) {
       Objects.requireNonNull(product, "Product is required");

       products.set(
               findIndexByIdOrThrow(product.getId()),
               product
       );
    }

    private int findIndexById(int id) {
        for(int i = 0; i < products.size(); i++) {
            if(products.get(i).getId() == id) {
                return i;
            }
        }

        return -1;
    }

    private int findIndexByIdOrThrow(int id) {
        int index = findIndexById(id);

        if(index == -1) {
            throw new ProductNotFoundException(
                    "Product not found: " + id
            );
        }

        return index;
    }

    public List<Product> findByPriceRange(BigDecimal min, BigDecimal max) {

        if(min == null || max == null || min.signum() < 0 || min.compareTo(max) > 0) {
            throw new IllegalArgumentException(
                    "Invalid price range"
            );
        }

        return products.stream()
                .filter(product ->
                        product.getPrice().compareTo(min) >= 0
                        && product.getPrice().compareTo(max) <= 0
                )
                .toList();
    }

    public BigDecimal getTotalPrice() {
        return products.stream()
                .map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void deleteAll() {
        products.removeAll(products);
    }

    public List<Product> findByName(String name) {

        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Product name is required"
            );
        }

        String keyword = name.strip()
                .toLowerCase(Locale.ROOT);

        return products.stream()
                .filter(product ->
                        product.getName()
                                .toLowerCase(Locale.ROOT)
                                .contains(keyword)
                )
                .toList();
    }
}
