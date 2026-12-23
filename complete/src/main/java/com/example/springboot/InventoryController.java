package com.example.springboot;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InventoryController {

    public record Product(int id, String name, int quantity) {}

    @GetMapping("/api/inventory")
    public List<Product> inventory() {
        return List.of(
            new Product(1, "Laptop", 12),
            new Product(2, "Keyboard", 30),
            new Product(3, "Monitor", 18)
        );
    }

    @GetMapping("/api/version")
    public Map<String, String> version() {
        return Map.of(
            "application", "springboot-inventory",
            "version", "1.0.0",
            "owner", "Lorenzo Douglas"
        );
    }
}
