package com.shopping.product_service.service;

import java.util.List;
import com.shopping.product_service.dto.ProductRequestDto;
import com.shopping.product_service.dto.ProductResponseDto;

public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto productRequest);

    ProductResponseDto updateProduct(Long productId, ProductRequestDto productRequest);

    ProductResponseDto getProductById(Long productId);

    List<ProductResponseDto> getAllActiveProducts();

    void deleteProduct(Long productId);
}
