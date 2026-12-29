package com.example.orders.product;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;   

    }

    public Product reserveStock(String sku, int quantity) {
        Product p = repository.findBySku(sku).orElseThrow(() -> new IllegalArgumentException("Unknown product sku: " + sku)); 
        p.decreaseStock(quantity);
        return repository.save(p);
    }
}
