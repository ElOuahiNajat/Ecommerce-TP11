package com.example.ecommercebackend.service;

import com.example.ecommercebackend.model.CategoryEntity;
import com.example.ecommercebackend.repository.CategoryRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    // CREATE
    public CategoryEntity create(CategoryEntity category) {
        return categoryRepository.save(category);
    }

    // GET BY ID
    public CategoryEntity get(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Category not found with id = " + id));
    }

    // LIST ALL
    public List<CategoryEntity> list() {
        return categoryRepository.findAll();
    }

    // UPDATE
    public CategoryEntity update(Long id, CategoryEntity categoryData) {
        CategoryEntity existing = get(id); // récupère l'ancien sinon erreur

        existing.setName(categoryData.getName());
        existing.setDescription(categoryData.getDescription());

        return categoryRepository.save(existing);
    }

    // DELETE
    public void delete(Long id) {
        if (!categoryRepository.existsById(id)) {
            throw new EntityNotFoundException("Category not found with id = " + id);
        }
        categoryRepository.deleteById(id);
    }
}
