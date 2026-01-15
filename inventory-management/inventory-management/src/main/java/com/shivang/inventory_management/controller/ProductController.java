package com.shivang.inventory_management.controller;

import com.shivang.inventory_management.model.Product;
import com.shivang.inventory_management.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // 1. Announces "I am an API"
@RequestMapping("/api/products") // 2. The base URL address
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Endpoint 1: Get all products
    // URL: GET http://localhost:8080/api/products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Endpoint 2: Buy a product (Reduce stock)
    // URL: POST http://localhost:8080/api/products/{id}/buy?amount=1
    @PostMapping("/{id}/buy")
    public ResponseEntity<?> buyProduct(@PathVariable Long id,
                                        @RequestParam(defaultValue = "1") int amount) {
        try {
            // Call the Manager to do the work
            Product updatedProduct = productService.updateStock(id, amount);

            // Return 200 OK with the updated data
            return ResponseEntity.ok(updatedProduct);

        } catch (RuntimeException e) {
            // Optimized: Catch errors and return 400 Bad Request instead of crashing
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}