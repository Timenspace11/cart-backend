package com.shopping.product_service.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.shopping.product_service.entity.Category;

import lombok.Data;

@Data
public class ProductResponseDto {

    private Long productId;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private Category category;
    private Boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
