package com.shop.product.service;

import com.shop.product.model.Product;
import com.shop.product.repository.ProductRepository;

import java.util.List;

public class ProductService {

    private final ProductRepository repository =
            new ProductRepository();

    public void createProduct(Product product) {
        repository.save(product);
    }

    public List<Product> getProducts() {
        return repository.findAll();
    }
}
