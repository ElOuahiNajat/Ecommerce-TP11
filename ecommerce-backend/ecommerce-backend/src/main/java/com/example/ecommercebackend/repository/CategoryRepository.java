package com.example.ecommercebackend.repository;

import com.example.ecommercebackend.model.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {}