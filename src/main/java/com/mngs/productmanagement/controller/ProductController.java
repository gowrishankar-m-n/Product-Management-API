package com.mngs.productmanagement.controller;

import com.mngs.productmanagement.entity.Product;
import com.mngs.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @PostMapping
    public ResponseEntity<Product> create(@RequestBody Product product) {
        return ResponseEntity.ok(service.createProduct(product));
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAll() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id) {
        return service.getProductById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id, @RequestBody Product product) {
        return service.updateProduct(id, product)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return service.deleteProduct(id) ?
                ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> byCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.getProductsByCategory(category));
    }

    @GetMapping("/price-range")
    public ResponseEntity<List<Product>> byPriceRange(@RequestParam BigDecimal minPrice,
                                                      @RequestParam BigDecimal maxPrice) {
        return ResponseEntity.ok(service.getProductsByPriceRange(minPrice, maxPrice));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Product>> searchByName(@RequestParam String name) {
        return ResponseEntity.ok(service.searchProductsByName(name));
    }

    @GetMapping("/in-stock")
    public ResponseEntity<List<Product>> inStock() {
        return ResponseEntity.ok(service.getInStockProducts());
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> sorted(@RequestParam String sortBy,
                                                @RequestParam(defaultValue = "asc") String sortDirection) {
        return ResponseEntity.ok(service.getSortedProducts(sortBy, sortDirection));
    }

    @GetMapping("/category/{category}/count")
    public ResponseEntity<Long> countByCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.countProductsByCategory(category));
    }
}
