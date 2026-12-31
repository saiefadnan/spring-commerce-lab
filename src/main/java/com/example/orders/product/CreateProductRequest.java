package com.example.orders.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateProductRequest(@NotBlank @Size(max = 64) String sku, @NotBlank @Size(max = 255) String name, @NotNull @Positive BigDecimal price,  @PositiveOrZero int stock) { }
