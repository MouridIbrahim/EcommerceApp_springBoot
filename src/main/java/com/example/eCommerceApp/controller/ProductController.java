package com.example.eCommerceApp.controller;
import com.example.eCommerceApp.models.Product;
import com.example.eCommerceApp.services.Services;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final Services productService;

    public ProductController(Services productService) {
        this.productService = productService;
    }

    @PostMapping
    public Product createProduct(@RequestBody ProductRequest request) {
        return productService.createProduct(
                request.getName(),
                request.getPrice(),
                request.getStockQuantity()
        );
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/search")
    public List<Product> searchProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) Integer minStock) {

        if (name != null) {
            return productService.getProductsByName(name);
        } else if (maxPrice != null) {
            return productService.getProductCheaperThan(maxPrice);
        } else if (minStock != null) {
            return productService.getProductsInStock(minStock);
        } else {
            return productService.getAllProducts();
        }
    }
}

// DTO for request body
class ProductRequest {
    private String name;
    private Double price;
    private Integer stockQuantity;

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
}
