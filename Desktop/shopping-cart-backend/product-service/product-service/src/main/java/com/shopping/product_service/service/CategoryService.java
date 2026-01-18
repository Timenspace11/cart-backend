package com.shopping.product_service.service;

import java.util.List;

import com.shopping.product_service.dto.CategoryRequestDto;
import com.shopping.product_service.entity.Category;


public interface CategoryService {

    Category createCategory(CategoryRequestDto category);

    Category getCategoryById(Long categoryId);

    List<Category> getAllCategories();
}
