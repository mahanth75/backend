package com.handloom.handloombackend.controller;

import com.handloom.handloombackend.entity.Product;
import com.handloom.handloombackend.repository.ProductRepository;
import com.handloom.handloombackend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/artisan/{artisanId}")
    public Product addProduct(@PathVariable Long artisanId, @RequestBody Product product) {
        var artisan = userRepository.findById(artisanId)
                .orElseThrow(() -> new RuntimeException("Artisan not found"));

        product.setArtisan(artisan);
        product.setAvailable(product.getStockQuantity() > 0);

        return productRepository.save(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/available")
    public List<Product> getAvailableProducts() {
        return productRepository.findByAvailableTrue();
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @GetMapping("/search")
    public List<Product> searchByCategory(@RequestParam String category) {
        return productRepository.findByCategoryContainingIgnoreCase(category);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id, @RequestBody Product updatedProduct) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setProductName(updatedProduct.getProductName());
        product.setCategory(updatedProduct.getCategory());
        product.setFabricType(updatedProduct.getFabricType());
        product.setRegion(updatedProduct.getRegion());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        product.setStockQuantity(updatedProduct.getStockQuantity());
        product.setImageUrl(updatedProduct.getImageUrl());
        product.setAvailable(updatedProduct.getStockQuantity() > 0);

        return productRepository.save(product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
        return "Product deleted successfully";
    }
}