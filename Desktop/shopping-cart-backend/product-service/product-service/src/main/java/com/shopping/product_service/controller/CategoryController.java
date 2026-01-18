package com.shopping.product_service.controller;

import com.shopping.product_service.dto.CategoryRequestDto;
import com.shopping.product_service.dto.CategoryResponseDto;
import com.shopping.product_service.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    // 1️⃣ Create Category
    @PostMapping
    public ResponseEntity<Map<String, Object>> createCategory(
            @RequestBody CategoryRequestDto requestDto) {

        CategoryResponseDto response = categoryService.createCategory(requestDto);
        Long id = response.getId();
        Map<String, Object> responseBody = new HashMap<>();
        responseBody.put("id", id);
        responseBody.put("message", "Category created successfully");
        return new ResponseEntity<>(responseBody, HttpStatus.CREATED);
    }

    // 2️⃣ Get Category by ID
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getCategoryById(@PathVariable Long id) {
        CategoryResponseDto response = categoryService.getCategoryById(id);
        Map<String, Object> responseBody = new HashMap<>();
        if (response == null) {
            responseBody.put("message", "Category not found with id: " + id);
            return new ResponseEntity<>(responseBody, HttpStatus.NOT_FOUND);
        } 
        responseBody.put("message", "Category retrieved successfully");
        responseBody.put("Category", response);
        
        return ResponseEntity.ok(responseBody);
    }

    // 3️⃣ Get All Active Categories
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllCategories() {
        Map<String, Object> responseBody = new HashMap<>();
        if (categoryService.getAllCategories().isEmpty()) {
            responseBody.put("message", "No categories found");
            responseBody.put("categories", List.of());
            return new ResponseEntity<>(responseBody, HttpStatus.NOT_FOUND);
        }
        responseBody.put("categories", categoryService.getAllCategories());
        return ResponseEntity.ok(responseBody); 
    }

    // // 4️⃣ Delete (Soft Delete) Category
    // @DeleteMapping("/{id}")
    // public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
    //     categoryService.deleteCategory(id);
    //     return ResponseEntity.noContent().build();
    // }
}
