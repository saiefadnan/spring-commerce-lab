package com.example.orders.product;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.PositiveOrZero;

public record CreateProductRequest(@Pattern(regexp = "^[A-Z0-9]+(-[A-Z0-9]+)*$",  message = "must be uppercase letters and digits, separated by single hyphens") @NotBlank @Size(max = 64) String sku, @NotBlank @Size(max = 255) String name, @NotNull @Positive BigDecimal price,  @NotNull @PositiveOrZero Integer stock) { }
