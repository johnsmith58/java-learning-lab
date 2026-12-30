import collection.src.exception.ProductNotFoundException;
import collection.src.model.Product;
import collection.src.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args)
    {
        ProductRepository productRepository = new ProductRepository();

        productRepository.save(
                new Product(1, "Laptop", new BigDecimal("20.00"))
        );
        productRepository.save(
                new Product(2, "Mouse", new BigDecimal("30.00"))
        );

        productRepository.findAll().forEach(System.out::println);

        System.out.println(productRepository.findById(1));

        productRepository.deleteById(1);
        System.out.println("Count: " + productRepository.count());

        try {
            productRepository.findById(1);
        } catch (ProductNotFoundException e) {
            System.out.println(e.getMessage());
        }

        productRepository.update(
                new Product(2, "Keyboard", new BigDecimal("10.00"))
        );
        productRepository.findAll().forEach(System.out::println);


        productRepository.save(
                new Product(3, "Mouse 1", new BigDecimal("10.00"))
        );
        productRepository.save(
                new Product(4, "Mouse 2", new BigDecimal("20.00"))
        );
        productRepository.save(
                new Product(5, "Mouse 3", new BigDecimal("30.00"))
        );
        productRepository.save(
                new Product(6, "Mouse 4", new BigDecimal("40.00"))
        );

        System.out.println("\n========All products========");
        productRepository.findAll().forEach(System.out::println);


        System.out.println("\n========search price range products========");
        productRepository.findByPriceRange(new BigDecimal("10.00"), new BigDecimal("30.00")).forEach(System.out::println);

        System.out.println("\n========total price========");
        System.out.println("Total price " + productRepository.getTotalPrice());

        System.out.println("\n========search name products========");
        productRepository.findByName("Mou").forEach(System.out::println);

        productRepository.deleteAll();

        System.out.println("\n========All products========");
        productRepository.findAll().forEach(System.out::println);

    }
}