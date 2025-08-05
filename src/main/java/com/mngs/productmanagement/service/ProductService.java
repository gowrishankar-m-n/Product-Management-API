package com.mngs.productmanagement.service;

import com.mngs.productmanagement.entity.Product;
import com.mngs.productmanagement.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Product createProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return repository.findById(id);
    }

    public Optional<Product> updateProduct(Long id, Product updated) {
        return repository.findById(id).map(p -> {
            p.setName(updated.getName());
            p.setDescription(updated.getDescription());
            p.setCategory(updated.getCategory());
            p.setPrice(updated.getPrice());
            p.setStockQuantity(updated.getStockQuantity());
            return repository.save(p);
        });
    }

    public boolean deleteProduct(Long id) {
        return repository.findById(id).map(p -> {
            repository.delete(p);
            return true;
        }).orElse(false);
    }

    public List<Product> getProductsByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public List<Product> getProductsByPriceRange(BigDecimal min, BigDecimal max) {
        return repository.findByPriceBetween(min, max);
    }

    public List<Product> searchProductsByName(String name) {
        return repository.findByNameContainingIgnoreCase(name);
    }

    public List<Product> getInStockProducts() {
        return repository.findByInStockTrue();
    }

    public List<Product> getSortedProducts(String sortBy, String direction) {
        Sort sort = direction.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        return repository.findAll(sort);
    }

    public long countProductsByCategory(String category) {
        return repository.countByCategoryIgnoreCase(category);
    }
}
