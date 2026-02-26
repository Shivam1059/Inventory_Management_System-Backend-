package com.example.invertorymanagementsystem.controller;


import com.example.invertorymanagementsystem.entity.Product;
import com.example.invertorymanagementsystem.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    // Constructor Injection (Best Practice)
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // 1. Get All Products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> products = productService.findAll();
        return ResponseEntity.ok(products);
    }

    // 2. Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Product product = productService.findById(id);
        return ResponseEntity.ok(product);
    }

    // 3. Create New Product
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        Product savedProduct = productService.save(product);
        return ResponseEntity.ok(savedProduct);
    }

    // 4. Update Product (If not found → error from service)
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable int id,
                                                @RequestBody Product product) {

        // Set ID from path to ensure correct update
        product.setId(id);

        productService.update(product);
        return ResponseEntity.ok("Product updated successfully");
    }

    // 5. Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id) {
        productService.deleteById(id);
        return ResponseEntity.ok("Product deleted successfully");
    }
}
