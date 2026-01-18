package com.shopping.product_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.shopping.product_service.model.ProductDto;

@RestController
@RequestMapping("/products")
public class ProductController {

    @GetMapping("/{productId}")
    public ResponseEntity<Map<String, Object>> getProductById(
            @PathVariable("productId") Long productId
    ) {
        Map<String, Object> response = new HashMap<>();
        // Placeholder: service call goes here later
        return ResponseEntity.ok(response);
    }

    @PostMapping("/add")
    public ResponseEntity<Map<String, Object>> addProduct(
            @RequestBody ProductDto productDto
    ) {
        Map<String, Object> response = new HashMap<>();
        // Placeholder: service call goes here later
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update")
    public ResponseEntity<Map<String, Object>> updateProduct(
            @RequestBody ProductDto productDto
    ) {
        Map<String, Object> response = new HashMap<>();
        // Placeholder: service call goes here later
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{productId}")
    public ResponseEntity<Map<String, Object>> deleteProduct(
            @PathVariable("productId") Long productId
    ) {
        Map<String, Object> response = new HashMap<>();
        // Placeholder: service call goes here later
        return ResponseEntity.ok(response);
    }
}
