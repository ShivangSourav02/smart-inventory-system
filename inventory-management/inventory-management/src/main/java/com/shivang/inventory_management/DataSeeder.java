package com.shivang.inventory_management;

import com.shivang.inventory_management.model.Product;
import com.shivang.inventory_management.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component // 1. Tells Spring to look at this file
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;

    public DataSeeder(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // 2. Check if DB is empty so we don't add duplicates on every restart
        if (productRepository.count() == 0) {

            Product p1 = new Product(null, "Gaming Laptop", 10, 1200.00, 0L);
            Product p2 = new Product(null, "Wireless Mouse", 50, 25.50, 0L);
            Product p3 = new Product(null, "Mechanical Keyboard", 20, 85.00, 0L);
            Product p4 = new Product(null, "27-inch Monitor", 15, 300.00, 0L);

            productRepository.saveAll(Arrays.asList(p1, p2, p3, p4));

            System.out.println("--- Data Seeding Completed: 4 Products Added ---");
        }
    }
}