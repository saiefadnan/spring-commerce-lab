package com.example.orders.product;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProductService {
    private final ProductRepository repository;
    public ProductService(ProductRepository repository) {
        this.repository = repository;   

    }

    private Product loadBySku(String sku){
        return repository.findBySku(sku).orElseThrow(() -> new IllegalArgumentException("Unknown product sku: " + sku));
    }

    @Transactional(readOnly = true)
    public Product reserveStock(String sku, int quantity) {
        Product product = loadBySku(sku);
        product.decreaseStock(quantity);
        return product;
    }

    @Transactional
    public void reserveAll(List<StockRequest> requests) {
        for(StockRequest request : requests){
            Product product = loadBySku(request.sku());
            product.decreaseStock(request.quantity());
        }
    }

    @Transactional(readOnly = true)
    public Product getProductBySku(String sku) {
        return loadBySku(sku);
    }
}
