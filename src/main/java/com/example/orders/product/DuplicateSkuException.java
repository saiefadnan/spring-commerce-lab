package com.example.orders.product;

public class DuplicateSkuException extends RuntimeException {
    public DuplicateSkuException(String sku) {
        super("Product already exists: " + sku);
    }
}
