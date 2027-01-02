package com.example.orders.product;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.orders.web.PageResponse;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;

import java.net.URI;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{sku}")
    public ProductResponse getBySku(@PathVariable String sku) {
        return ProductResponse.from(productService.getProductBySku(sku));
    }

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(@Valid @RequestBody CreateProductRequest request) {
        Product product = productService.createProduct(request);
        ProductResponse response = ProductResponse.from(product);
        URI location = URI.create("/api/v1/products/" + product.getSku());
        return ResponseEntity.created(location).body(response);
    }
    
    @GetMapping
    PageResponse<ProductResponse> listProducts(@PageableDefault(sort = "sku") Pageable pageable) {
        Page<ProductResponse> page = productService.listProducts(pageable).map(ProductResponse::from);
        return PageResponse.from(page);
    }
}
