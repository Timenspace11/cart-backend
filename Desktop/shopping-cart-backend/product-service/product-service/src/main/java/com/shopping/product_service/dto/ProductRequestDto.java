package com.shopping.product_service.dto;

import java.math.BigDecimal;

import com.shopping.product_service.entity.Category;

import lombok.Data;

@Data
public class ProductRequestDto {

    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantity;
    private Category category;
    private Boolean active;
    private Long categoryId;

}
