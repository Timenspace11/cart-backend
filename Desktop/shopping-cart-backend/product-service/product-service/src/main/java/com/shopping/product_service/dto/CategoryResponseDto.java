package com.shopping.product_service.dto;
import lombok.Data;

@Data
public class CategoryResponseDto {
    private Long id;
    private String name;
    private String description;
    // private Boolean isActive;
}

