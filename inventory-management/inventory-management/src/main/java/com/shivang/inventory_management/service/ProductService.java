package com.shivang.inventory_management.service;

import com.shivang.inventory_management.model.Product;
import com.shivang.inventory_management.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service // 1. Marks this as a "Manager"
public class ProductService {

    private final ProductRepository productRepository;

    // 2. Dependency Injection (Wiring the Librarian to the Manager)
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // --- READ OPERATIONS ---
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // --- WRITE OPERATIONS (The Optimized Part) ---

    @Transactional // 3. Ensures "All or Nothing"
    public Product updateStock(Long id, int quantityToDeduct) {
        // Step A: Find the product
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));

        // Step B: Update logic
        if (product.getQuantity() < quantityToDeduct) {
            throw new RuntimeException("Not enough stock available!");
        }

        // Step C: Change the value
        // Note: We don't need to call .save() explicitly here!
        // Because of @Transactional, Spring automatically saves changes at the end.
        product.setQuantity(product.getQuantity() - quantityToDeduct);

        return product;
        // If someone else modified this product while we were running Step B,
        // Spring will detect the version mismatch here and throw an error automatically.
    }
}