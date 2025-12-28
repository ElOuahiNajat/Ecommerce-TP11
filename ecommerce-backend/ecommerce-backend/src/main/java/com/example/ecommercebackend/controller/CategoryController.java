package com.example.ecommercebackend.controller;

import com.example.ecommercebackend.model.CategoryEntity;
import com.example.ecommercebackend.service.CategoryService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "http://localhost:4200")  // Angular
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    // LIST ALL
    @GetMapping
    public List<CategoryEntity> list() {
        return categoryService.list();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public CategoryEntity get(@PathVariable Long id) {
        return categoryService.get(id);
    }

    // CREATE
    @PostMapping
    public CategoryEntity create(@RequestBody CategoryEntity category) {
        return categoryService.create(category);
    }

    // UPDATE
    @PutMapping("/{id}")
    public CategoryEntity update(@PathVariable Long id, @RequestBody CategoryEntity category) {
        return categoryService.update(id, category);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

