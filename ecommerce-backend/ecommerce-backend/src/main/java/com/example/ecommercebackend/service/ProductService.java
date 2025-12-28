package com.example.ecommercebackend.service;

import com.example.ecommercebackend.model.ProductEntity;
import com.example.ecommercebackend.model.CategoryEntity;
import com.example.ecommercebackend.repository.ProductRepository;
import com.example.ecommercebackend.repository.CategoryRepository;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // CREATE
    public ProductEntity create(ProductEntity product) {
        validateCategory(product.getCategory().getId());
        return productRepository.save(product);
    }

    // GET BY ID
    public ProductEntity get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found with id = " + id));
    }

    // LIST ALL
    public List<ProductEntity> list() {
        return productRepository.findAll();
    }

    // LIST BY CATEGORY
    public List<ProductEntity> listByCategory(Long categoryId) {
        validateCategory(categoryId);
        return productRepository.findByCategoryId(categoryId);
    }

    // UPDATE
    public ProductEntity update(Long id, ProductEntity productData) {
        ProductEntity existing = get(id);

        existing.setName(productData.getName());
        existing.setPrice(productData.getPrice());
        existing.setStock(productData.getStock());

        // Vérifier catégorie envoyée
        validateCategory(productData.getCategory().getId());
        existing.setCategory(productData.getCategory());

        return productRepository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new EntityNotFoundException("Product not found with id = " + id);
        }
        productRepository.deleteById(id);
    }

    // Vérifie que la catégorie existe
    private CategoryEntity validateCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Category not found with id = " + categoryId
                ));
    }
}
