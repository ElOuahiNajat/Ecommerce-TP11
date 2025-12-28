package com.example.ecommercebackend.controller;

import com.example.ecommercebackend.model.ProductEntity;
import com.example.ecommercebackend.service.ProductService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "http://localhost:4200")  // Angular
public class ProductController {

    @Autowired
    private ProductService productService;

    // LIST ALL
    @GetMapping
    public List<ProductEntity> list() {
        return productService.list();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public ProductEntity get(@PathVariable Long id) {
        return productService.get(id);
    }

    // LIST BY CATEGORY
    @GetMapping("/category/{categoryId}")
    public List<ProductEntity> listByCategory(@PathVariable Long categoryId) {
        return productService.listByCategory(categoryId);
    }

    // CREATE
    @PostMapping
    public ProductEntity create(@RequestBody ProductEntity product) {
        return productService.create(product);
    }

    // UPDATE
    @PutMapping("/{id}")
    public ProductEntity update(@PathVariable Long id, @RequestBody ProductEntity product) {
        return productService.update(id, product);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

