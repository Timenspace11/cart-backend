package com.shopping.order_cart_service.model;

import lombok.Data;

@Data
public class OrderItemResponseDto {
    private Long id;
    private Long productId;
    private Integer quantity;
    private Double price;
}