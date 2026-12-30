package com.example.orders.product;

import java.math.BigDecimal;

public record ProductResponse(String sku, String name, BigDecimal price, boolean inStock) {
    public static ProductResponse from(Product product){
        return new ProductResponse(product.getSku(), product.getName(), product.getPrice(), product.isInStock());
    }
}
