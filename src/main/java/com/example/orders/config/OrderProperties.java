package com.example.orders.config;

import java.time.Duration;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Validated 
@ConfigurationProperties("app.orders")
public record OrderProperties(
    @Min(1)
    @Max(100)
    int maxItemsPerOrder,
    @NotBlank
    @Pattern(regexp = "[A-Z]{3}") 
    String currency,
    @NotNull
    Duration paymentTimeout
) {}
