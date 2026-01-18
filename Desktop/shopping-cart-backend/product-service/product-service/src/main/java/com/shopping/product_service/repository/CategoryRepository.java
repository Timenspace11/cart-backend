package com.shopping.product_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shopping.product_service.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Optional custom queries (future use)
    boolean existsByName(String name);
}
