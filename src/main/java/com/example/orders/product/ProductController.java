package com.example.orders.product;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.orders.web.InvalidSortException;
import com.example.orders.web.PageResponse;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.net.URI;
import java.util.Set;

import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    private static final Set<String> SORTABLE = Set.of("sku", "name", "price");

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
    PageResponse<ProductResponse> listProducts(@RequestParam(required = false) String name,  @RequestParam(required = false) BigDecimal minPrice,
                                           @RequestParam(required = false) BigDecimal maxPrice, @PageableDefault(size = 20, sort = "sku") Pageable pageable) {
        for(Sort.Order order : pageable.getSort()){
            if(!SORTABLE.contains(order.getProperty())){
                throw new InvalidSortException(order.getProperty());
            }
        }
        Page<ProductResponse> page = productService.listProducts(name, minPrice, maxPrice, pageable).map(ProductResponse::from);
        return PageResponse.from(page);
    }
}
