package com.example.orders.product;

import java.time.Clock;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import java.math.BigDecimal;

@Service
public class ProductService {
    private final ProductRepository repository;
    private final Clock clock;

    public ProductService(ProductRepository repository, Clock clock) {
        this.repository = repository;
        this.clock = clock;
    }

    private Product loadBySku(String sku){
        return repository.findBySku(sku).orElseThrow(() -> new ProductNotFoundException(sku));
    }

    @Transactional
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

    @Transactional
    public Product createProduct(CreateProductRequest request) {
        if(repository.findBySku(request.sku()).isPresent()){
            throw new DuplicateSkuException(request.sku());
        }
        Product product = new Product(request.sku(), request.name(), request.price(), request.stock(), clock.instant());
        return repository.save(product);
    }

    @Transactional(readOnly = true)
    public Page<Product> listProducts(String name, BigDecimal minPrice, BigDecimal maxPrice,Pageable pageable) {
        Specification<Product> spec = Specification.unrestricted();
        if (name != null && !name.isBlank()) {
            spec = spec.and(ProductSpecifications.nameContains(name));
        }
        if (minPrice != null) {
            spec = spec.and(ProductSpecifications.greaterThanOrEqualTo(minPrice));
        }
        if (maxPrice != null) {
            spec = spec.and(ProductSpecifications.lessThanOrEqualTo(maxPrice));
        }
        Sort stableSort = pageable.getSort().and(Sort.by("sku"));   
        Pageable stable = PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), stableSort);
        return repository.findAll(spec, stable);
    }
}
