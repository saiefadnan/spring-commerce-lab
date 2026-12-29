package com.example.orders.product;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;   

    }

    @Transactional
    public Product reserveStock(String sku, int quantity) {
        Product product = repository.findBySku(sku).orElseThrow(() -> new IllegalArgumentException("Unknown product sku: " + sku)); 
        product.decreaseStock(quantity);
        return product;
    }
}
