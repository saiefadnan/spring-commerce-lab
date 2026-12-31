package com.example.orders.product;

import java.math.BigDecimal;

public record CreateProductRequest(String sku, String name, BigDecimal price, int stock) { }
