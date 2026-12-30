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


//ProductRepository productRepository = new ProductRepository();
//
//        productRepository.save(
//                new Product(1, "Laptop", new BigDecimal("20.00"))
//        );
//        productRepository.save(
//                new Product(2, "Mouse", new BigDecimal("30.00"))
//        );
//
//        productRepository.findAll().forEach(System.out::println);
//
//        System.out.println(productRepository.findById(1));
//
//        productRepository.deleteById(1);
//        System.out.println("Count: " + productRepository.count());
//
//        try {
//        productRepository.findById(1);
//        } catch (ProductNotFoundException e) {
//        System.out.println(e.getMessage());
//        }
//
//        productRepository.update(
//                new Product(2, "Keyboard", new BigDecimal("10.00"))
//        );
//        productRepository.findAll().forEach(System.out::println);
//
//
//        productRepository.save(
//                new Product(3, "Mouse 1", new BigDecimal("10.00"))
//        );
//        productRepository.save(
//                new Product(4, "Mouse 2", new BigDecimal("20.00"))
//        );
//        productRepository.save(
//                new Product(5, "Mouse 3", new BigDecimal("30.00"))
//        );
//        productRepository.save(
//                new Product(6, "Mouse 4", new BigDecimal("40.00"))
//        );
//
//        System.out.println("\n========All products========");
//        productRepository.findAll().forEach(System.out::println);
//
//
//        System.out.println("\n========search price range products========");
//        productRepository.findByPriceRange(new BigDecimal("10.00"), new BigDecimal("30.00")).forEach(System.out::println);
//
//        System.out.println("\n========total price========");
//        System.out.println("Total price " + productRepository.getTotalPrice());
//
//        System.out.println("\n========search name products========");
//        productRepository.findByName("Mou").forEach(System.out::println);
//
//        productRepository.deleteAll();
//
//        System.out.println("\n========All products========");
//        productRepository.findAll().forEach(System.out::println);