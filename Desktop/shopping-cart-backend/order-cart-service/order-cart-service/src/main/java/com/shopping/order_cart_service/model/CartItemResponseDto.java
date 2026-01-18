package com.shopping.order_cart_service.model;

import lombok.Data;

@Data
public class CartItemResponseDto {
    private Long id;
    private Long productId;
    private Integer quantity;
}