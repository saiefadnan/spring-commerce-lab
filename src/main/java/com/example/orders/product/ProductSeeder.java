package com.example.orders.product;

import java.math.BigDecimal;
import java.time.Clock;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class ProductSeeder implements CommandLineRunner{
    private static final Logger log = LoggerFactory.getLogger(ProductSeeder.class);
    private final ProductRepository products;
    private final Clock clock;
    
    public ProductSeeder(ProductRepository products, Clock clock) {
        this.products = products;
        this.clock = clock;
    }

    @Override
    public void run(String... args){
        if(products.findBySku("TSHIRT-01").isPresent()){
            log.info("Seed product already exists");
            return;
        }
        Product saved = products.save(new Product("TSHIRT-01", "T-Shirt", new BigDecimal("19.99"), 100, clock.instant()));
        log.info("Seed product saved with id={}", saved.getId());
    }
}
